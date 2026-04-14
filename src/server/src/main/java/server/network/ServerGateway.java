package server.network;

import api.commands.responses.ErrorResponse;
import api.exceptions.ApiPacketException;
import api.utils.SerializationUnit;
import core.protocol.Request;
import core.protocol.Response;
import java.io.IOException;
import java.net.BindException;
import java.net.InetSocketAddress;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import server.commands.basic.ServerRequest;
import server.exceptions.ServerAuthenticationException;
import server.exceptions.ServerClientException;
import server.exceptions.ServerNetworkException;
import server.processor.CommandProcessor;
import server.processor.LoginManager;
import shared.exceptions.SharedValidatorException;
import shared.loggers.Logger;
import shared.rules.Validator;

/**
 * Класс, реализующий серверную логику с многопоточной обработкой.
 *
 * @author rinat
 */
public class ServerGateway {
    private static final int PROCESS_THREADS = Runtime.getRuntime().availableProcessors();
    private static final int MAX_CONNECTIONS = 1000;
    private final Validator<Request> requestValidator;
    private final Logger logger;
    private final int port;
    private final AtomicInteger currentCount = new AtomicInteger(0);
    private final CommandProcessor serverManager;
    private final int timeouts;
    private final LoginManager loginManager;
    private final ExecutorService readExecutor;
    private final ExecutorService processExecutor;
    private final ConcurrentHashMap<SelectionKey, ReentrantLock> keyLocks =
            new ConcurrentHashMap<>();
    private ServerSocketChannel channel;
    private Selector selector;
    private volatile boolean running = false;

    /**
     * Конструктор класса.
     *
     * @param port Порт сервера
     * @param logger Класс для вывода логов
     * @param processor Класс для управления командами
     * @param loginManager Класс для аутентификации
     * @param requestValidator Проверка правильности запроса
     */
    public ServerGateway(int port, Logger logger, int timeouts,
                         CommandProcessor processor, LoginManager loginManager,
                         Validator<Request> requestValidator) {
        this.port = port;
        this.logger = logger;
        this.timeouts = timeouts;
        this.serverManager = processor;
        this.loginManager = loginManager;
        this.requestValidator = requestValidator;
        this.readExecutor = Executors.newFixedThreadPool(PROCESS_THREADS);
        this.processExecutor = Executors.newFixedThreadPool(PROCESS_THREADS);
    }

    /**
     * Метод для запуска сервера.
     */
    public void run() throws ServerNetworkException {
        try {
            this.selector = Selector.open();
            this.channel = ServerSocketChannel.open();
            this.channel.configureBlocking(false);
            this.channel.bind(new InetSocketAddress(port));
            this.channel.register(selector, SelectionKey.OP_ACCEPT);

            this.running = true;
            logger.logMessage(String.format("Сервер запущен на порту %d",
                    port));
            logger.logMessage(String.format("Доступно процессоров: %d",
                    PROCESS_THREADS));
            logger.logMessage(String.format("Максимальное количество подключений: %d",
                    MAX_CONNECTIONS));

            while (running) {
                selector.select();
                final Set<SelectionKey> keys = selector.selectedKeys();
                final Iterator<SelectionKey> iterator = keys.iterator();

                while (iterator.hasNext()) {
                    final SelectionKey key = iterator.next();
                    iterator.remove();

                    if (!key.isValid()) {
                        continue;
                    }

                    if (key.isAcceptable()) {
                        handleAccept(key);
                    } else if (key.isReadable()) {
                        if (currentCount.get() >= MAX_CONNECTIONS) {
                            logger.logError("Достигнуто максимальное количество подключений");
                            continue;
                        }

                        final ReentrantLock keyLock = keyLocks.computeIfAbsent(key, k ->
                                new ReentrantLock());
                        if (keyLock.tryLock()) {
                            try {
                                key.interestOps(key.interestOps() & ~SelectionKey.OP_READ);
                                readExecutor.submit(() -> handleReadAsync(key));
                            } finally {
                                keyLock.unlock();
                            }
                        }
                    }
                }
            }
        } catch (IllegalArgumentException e) {
            throw new ServerNetworkException(String.format("неверный формат порта: %d", port));
        } catch (BindException e) {
            throw new ServerNetworkException("порт уже занят");
        } catch (IOException e) {
            throw new ServerNetworkException("возникла неожиданная ошибка");
        } finally {
            close();
        }
    }

    private void handleReadAsync(SelectionKey key) {
        if (!key.isValid()) {
            return;
        }

        final SocketChannel clientChannel = (SocketChannel) key.channel();
        final ClientDataHandler handler = (ClientDataHandler) key.attachment();

        try {
            final byte[] receivedData = handler.readData(clientChannel);
            if (receivedData.length > 0) {
                logger.logMessage(String.format("Получено сообщение весом %d байт",
                        receivedData.length));
                processExecutor.submit(() -> processRequestAsync(key, clientChannel,
                        handler, receivedData));
            }
        } catch (ServerNetworkException e) {
            logger.logError(String.format("Ошибка чтения: %s", e.getMessage()));
            restoreReadInterest(key);
        } catch (ServerClientException e) {
            handleClose(e.getMessage(), key);
        }
    }

    private void processRequestAsync(SelectionKey key, SocketChannel clientChannel,
                                     ClientDataHandler handler, byte[] receivedData) {
        try {
            Response response;
            final Request request = SerializationUnit.dencodeRequest(receivedData);
            try {
                requestValidator.validate(request);
                final InetSocketAddress clientAddress = (InetSocketAddress)
                        clientChannel.getRemoteAddress();

                response = serverManager.executeCommand(new ServerRequest(request,
                        loginManager.getUserLevel(clientAddress), clientAddress,
                        loginManager.getUserName(clientAddress)));
            } catch (SharedValidatorException | ServerAuthenticationException e) {
                response = new ErrorResponse(e.getMessage(), request.getType());
            } catch (IOException e) {
                response = new ErrorResponse("не удалось подтвердить пользователя",
                        request.getType());
            }
            sendResponseAsync(key, clientChannel, handler, response);
        } catch (ApiPacketException e) {
            logger.logError("ошибка парсинга запроса: " + e.getMessage());
            handleClose("Неверный формат запроса", key);
        }
    }

    private void sendResponseAsync(SelectionKey key, SocketChannel clientChannel,
                                   ClientDataHandler handler, Response response) {
        final ReentrantLock keyLock = keyLocks.get(key);
        if (keyLock != null) {
            keyLock.lock();
        }
        try {
            if (!key.isValid()) {
                return;
            }

            logger.logMessage(handler.sendResponse(clientChannel, response));
            restoreReadInterest(key);
        } catch (ServerNetworkException e) {
            logger.logError("ошибка отправки ответа: " + e.getMessage());
            restoreReadInterest(key);
        } catch (ServerClientException e) {
            handleClose(e.getMessage(), key);
        } finally {
            if (keyLock != null) {
                keyLock.unlock();
            }
        }
    }

    private void restoreReadInterest(SelectionKey key) {
        final ReentrantLock keyLock = keyLocks.get(key);
        if (keyLock != null) {
            keyLock.lock();
        }
        try {
            if (key.isValid()) {
                key.interestOps(SelectionKey.OP_READ);
                selector.wakeup();
            }
        } finally {
            if (keyLock != null) {
                keyLock.unlock();
            }
        }
    }

    private void handleAccept(SelectionKey key) throws ServerNetworkException {
        try {
            final ServerSocketChannel serverChannel = (ServerSocketChannel) key.channel();
            final SocketChannel clientChannel = serverChannel.accept();

            if (clientChannel != null) {
                clientChannel.configureBlocking(false);
                final ClientDataHandler handler = new ClientDataHandler(timeouts);
                final SelectionKey clientKey = clientChannel.register(selector,
                        SelectionKey.OP_READ, handler);
                keyLocks.put(clientKey, new ReentrantLock());

                final InetSocketAddress clientAddress = (InetSocketAddress)
                        clientChannel.getRemoteAddress();
                logger.logMessage(String.format("Клиент подключен: %s:%d (%d подключено)",
                        clientAddress.getHostString(), clientAddress.getPort(),
                        this.currentCount.incrementAndGet()));

                try {
                    loginManager.addClient(clientAddress);
                } catch (ServerAuthenticationException e) {
                    handleClose(e.getMessage(), clientKey);
                    throw new ServerNetworkException(e.getMessage());
                }
            }
        } catch (IOException e) {
            throw new ServerNetworkException("ошибка при принятии подключения");
        }
    }

    private void handleClose(String message, SelectionKey key) {
        final ReentrantLock keyLock = keyLocks.remove(key);
        if (keyLock != null) {
            keyLock.lock();
        }

        try {
            if (key.isValid()) {
                try {
                    final InetSocketAddress remoteAddress = (InetSocketAddress)
                            ((SocketChannel) key.channel()).getRemoteAddress();
                    loginManager.removeClient(remoteAddress);
                    key.channel().close();
                } catch (IOException e) {
                    logger.logError("неожиданная проблема при закрытии канала: " + e.getMessage());
                }

                logger.logMessage(String.format("Клиент отключен: %s (%d подключено)", message,
                        this.currentCount.decrementAndGet()));
                key.cancel();
            }
        } finally {
            if (keyLock != null) {
                keyLock.unlock();
            }
        }
    }

    private void close() {
        running = false;
        if (selector != null && selector.isOpen()) {
            for (SelectionKey key : selector.keys()) {
                if (key.isValid() && key.channel() instanceof SocketChannel) {
                    handleClose("Сервер остановлен", key);
                }
            }
        }
        readExecutor.shutdown();
        processExecutor.shutdown();
        try {
            if (selector != null && selector.isOpen()) {
                selector.close();
            }
            if (channel != null && channel.isOpen()) {
                channel.close();
            }

            logger.logMessage("Сервер остановлен. Ожидание завершения потоков...");

            if (!readExecutor.awaitTermination(2, java.util.concurrent.TimeUnit.SECONDS)) {
                readExecutor.shutdownNow();
            }
            if (!processExecutor.awaitTermination(2, java.util.concurrent.TimeUnit.SECONDS)) {
                processExecutor.shutdownNow();
            }

        } catch (IOException e) {
            logger.logError("ошибка при закрытии сервера");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            readExecutor.shutdownNow();
            processExecutor.shutdownNow();
        } finally {
            keyLocks.clear();
        }
    }
}
