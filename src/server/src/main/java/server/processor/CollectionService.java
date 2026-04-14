package server.processor;

import database.exceptions.DataBaseException;
import database.processor.DataBaseFacade;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import server.exceptions.ServerManagerException;
import shared.domain.StudyGroup;

/**
 * Класс менеджер, управляющий коллекцией учебных групп {@link StudyGroup}.
 *
 * @author rinat
 */
public class CollectionService {
    private final LocalDateTime timeCreated;
    private final Set<StudyGroup> storage;
    private final DataBaseFacade facade;
    private final ReadWriteLock lock;

    /**
     * Конструктор класса.
     */
    public CollectionService(DataBaseFacade facade) {
        this.storage = new LinkedHashSet<>();
        this.timeCreated = LocalDateTime.now();
        this.facade = facade;
        this.lock = new ReentrantReadWriteLock();
    }

    /**
     * Конструктор класса.
     */
    public CollectionService(DataBaseFacade facade, Set<StudyGroup> storage) {
        this.storage = storage;
        this.timeCreated = LocalDateTime.now();
        this.facade = facade;
        this.lock = new ReentrantReadWriteLock();
    }

    /**
     * Геттер для поля.
     *
     * @return Время создания
     */
    public LocalDateTime getTimeCreated() {
        return timeCreated;
    }

    /**
     * Геттер для поля.
     *
     * @return Хранилище
     */
    public Set<StudyGroup> getStorage() {
        return new LinkedHashSet<>(storage);
    }


    /**
     * Метод, реализующий команду info.
     *
     * @param user Пользователь
     * @param isSuper Уровень доступа
     * @return Результат
     */
    public String info(String user, boolean isSuper) {
        return String.format("Время создания - %s\nКоличество групп - %s",
                timeCreated, isSuper ? storage.size() : storage.stream().filter(group ->
                        group.getUser() != null && group.getUser().equals(user)).count());
    }

    /**
     * Метод, реализующий команду show.
     *
     * @return Результат
     */
    public String show(String user, boolean isSuper) {
        if (!storage.isEmpty()) {
            final var ref = new Object() {
                final StringBuilder result = new StringBuilder();
                boolean first = true;
            };
            System.out.println(isSuper);
            storage.stream().filter(group -> isSuper || (group.getUser() != null
                    && group.getUser().equals(user))).forEach(elem -> {
                        if (ref.first) {
                            ref.first = false;
                        } else {
                            ref.result.append("\n");
                        }
                        ref.result.append(elem.toString());
                    });
            if (ref.first) {
                return "Коллекция пуста!";
            }
            return ref.result.toString();
        } else {
            return "Коллекция пуста!";
        }
    }

    /**
     * Метод, реализующий команду add.
     *
     * @param studyGroup Учебная группа
     * @param user Пользователь
     * @return Результат
     * @throws ServerManagerException Ошибка замены ID
     */
    public String add(StudyGroup studyGroup, String user) throws ServerManagerException {
        lock.writeLock().lock();
        studyGroup.setUser(user);
        try {
            try {
                final int id = facade.addStudyGroup(studyGroup, user);
                studyGroup.setId(id);
            } catch (DataBaseException e) {
                throw new ServerManagerException(e.getMessage());
            }
            storage.add(studyGroup);
            return String.format("Учебная группа %s была добавлена!", studyGroup.getName());
        } finally {
            lock.writeLock().unlock();
        }
    }

    /**
     * Метод, реализующий команду update.
     *
     * @param id ID учебной группы
     * @param studyGroup Учебная группа
     * @param user Пользователь
     * @param isSuper Уровень доступа
     * @return Результат
     * @throws ServerManagerException Данный ID отсутствует
     */
    public String update(int id, StudyGroup studyGroup, String user, boolean isSuper)
            throws ServerManagerException {
        lock.writeLock().lock();
        try {
            if (storage.stream().map(StudyGroup::getId).toList().contains(id)) {
                try {
                    removeById(id, user, isSuper);
                    studyGroup.setId(id);
                    facade.addStudyGroup(studyGroup, user);
                    try {
                        facade.changeId(facade.addStudyGroup(studyGroup, user), id);
                    } catch (DataBaseException e) {
                        removeById(id, user, isSuper);
                        throw new ServerManagerException(e.getMessage());
                    }
                    storage.add(studyGroup);
                } catch (DataBaseException e) {
                    throw new ServerManagerException(e.getMessage());
                }
            } else {
                throw new ServerManagerException("в коллекции не существует данный <id>");
            }
            return String.format("Группа с id %s удалена, %s добавлена!",
                    id, studyGroup.getName());
        } finally {
            lock.writeLock().unlock();
        }
    }

    /**
     * Метод, реализующий команду remove_by_id.
     *
     * @param id ID учебной группы
     * @param user Пользователь
     * @param isSuper Уровень доступа
     * @return Результат
     * @throws ServerManagerException Данный ID отсутствует
     */
    public String removeById(int id, String user, boolean isSuper) throws ServerManagerException {
        lock.writeLock().lock();
        try {
            final StudyGroup studyGroup = findId(id);
            if (isSuper || (studyGroup.getUser() != null && studyGroup.getUser().equals(user))) {
                facade.removeStudyGroup(id);
                storage.remove(studyGroup);
                return String.format("Группа с id %s удалена!", id);
            }
            throw new ServerManagerException("такая группа не найдена");
        } catch (DataBaseException e) {
            throw new ServerManagerException(e.getMessage());
        } finally {
            lock.writeLock().unlock();
        }
    }

    /**
     * Метод, реализующий команду clear.
     *
     * @param user Пользователь
     * @param isSuper Уровень доступа
     * @return Результат
     * @throws ServerManagerException Не удалось очистить
     */
    public String clear(String user, boolean isSuper) throws ServerManagerException {
        lock.writeLock().lock();
        try {
            if (isSuper) {
                facade.clear();
                storage.clear();
            } else {
                for (StudyGroup studyGroup : storage.stream().filter(elem -> elem.getUser() != null
                        && elem.getUser().equals(user)).toList()) {
                    removeById(studyGroup.getId(), user, false);
                }
            }
            return "Коллекция очищена!";
        } catch (DataBaseException e) {
            throw new ServerManagerException(e.getMessage());
        } finally {
            lock.writeLock().unlock();
        }
    }

    /**
     * Метод, реализующий команду add_if_min.
     *
     * @param studyGroup Учебная группа
     * @param user Пользователь
     * @param isSuper Уровень доступа
     * @return Результат
     * @throws ServerManagerException Данная группа не минимальная
     */
    public String addIfMin(StudyGroup studyGroup, String user, boolean isSuper)
            throws ServerManagerException {
        lock.writeLock().lock();
        try {
            final Optional<StudyGroup> toCheck = this.storage.stream().filter(group -> isSuper
                    || (group.getUser() != null && group.getUser()
                    .equals(user))).min(Comparator.naturalOrder());
            if (toCheck.isEmpty()) {
                throw new ServerManagerException("не была найдена такая группа");
            }
            if (storage.isEmpty() || studyGroup.compareTo(toCheck.get()) > 0) {
                add(studyGroup, user);
                return String.format("Группа %s добавлена!", studyGroup.getName());
            } else {
                throw new ServerManagerException(String.format("группа %s не была добавлена: "
                        + "группа не минимальная", studyGroup.getName()));
            }
        } finally {
            lock.writeLock().unlock();
        }
    }

    /**
     * Метод, реализующий команду remove_lower.
     *
     * @param user Пользователь
     * @param isSuper Уровень доступа
     * @return Результат
     * @throws ServerManagerException Коллекция пуста
     */
    public String removeLower(String user, boolean isSuper) throws ServerManagerException {
        lock.writeLock().lock();
        try {
            if (!storage.isEmpty()) {
                final Optional<Integer> toCheck = storage.stream().filter(group -> isSuper
                                || (group.getUser() != null && group.getUser().equals(user)))
                        .min(StudyGroup::compareTo).map(StudyGroup::getId);
                if (toCheck.isPresent()) {
                    removeById(toCheck.get(), user, isSuper);
                    return "Минимальный элемент был удален!";
                }
                throw new ServerManagerException("не была найдена такая учебная группа");
            } else {
                throw new ServerManagerException("коллекция пуста");
            }
        } finally {
            lock.writeLock().unlock();
        }
    }

    /**
     * Метод, реализующий команду filter_contains_name.
     *
     * @param name Имя учебной группы
     * @param user Пользователь
     * @param isSuper Уровень доступа
     * @return Результат
     */
    public String filterContainsName(String name, String user, boolean isSuper) {
        if (storage.isEmpty()) {
            return "Коллекция пуста!";
        }
        final var ref = new Object() {
            final StringBuilder result = new StringBuilder();
            boolean first = true;
            int counter = 1;
        };
        storage.stream().filter(group -> isSuper || (group.getUser() != null
                && group.getUser().equals(user))).filter(elem -> elem.getName().toLowerCase()
                .contains(name.toLowerCase())).forEach(elem -> {
                    if (ref.first) {
                        ref.first = false;
                    } else {
                        ref.result.append("\n");
                    }
                    ref.result.append(String.format("%d. id - %d, name - \"%s\"",
                            ref.counter++, elem.getId(), elem.getName()));
                });
        return ref.result.isEmpty()
                ? "Отсутствуют элементы с таким именем!" : ref.result.toString();
    }

    /**
     * Метод, реализующий команду print_unique_should_be_expelled.
     *
     * @param user Пользователь
     * @param isSuper Уровень доступа
     * @return Результат
     */
    public String printUniqueShouldBeExpelled(String user, boolean isSuper) {
        if (storage.isEmpty()) {
            return "Коллекция пуста!";
        }
        final var ref = new Object() {
            final HashMap<Long, ArrayList<String>> groups = new HashMap<>();
            final StringBuilder result = new StringBuilder();
            boolean first = true;
            int counter = 1;
        };
        storage.stream().filter(group -> isSuper || (group.getUser() != null
                && group.getUser().equals(user))).forEach(elem -> {
                    if (ref.groups.containsKey(elem.getShouldBeExpelled())) {
                        ref.groups.get(elem.getShouldBeExpelled()).add(elem.getName());
                    } else {
                        ref.groups.put(elem.getShouldBeExpelled(),
                                new ArrayList<>(List.of(elem.getName())));
                    }
                });
        ref.groups.keySet().stream().toList().forEach(elem -> {
            if (ref.first) {
                ref.first = false;
            } else {
                ref.result.append("\n");
            }
            ref.result.append(String.format("%d. %d - %s", ref.counter++,
                    elem, ref.groups.get(elem)));
        });
        return ref.result.toString();
    }

    /**
     * Метод, реализующий команду print_field_descending_form_of_education.
     *
     * @param user Пользователь
     * @param isSuper Уровень доступа
     * @return Результат
     */
    public String printGetFieldDescendingFormOfEducation(String user, boolean isSuper) {
        if (storage.isEmpty()) {
            return "Коллекция пуста!";
        }
        final var ref = new Object() {
            final StringBuilder result = new StringBuilder();
            boolean first = true;
            int counter = 1;
        };
        storage.stream().filter(group -> isSuper || (group.getUser() != null
                && group.getUser().equals(user))).sorted(Comparator.reverseOrder())
                .forEach(group -> {
                    if (ref.first) {
                        ref.first = false;
                    } else {
                        ref.result.append("\n");
                    }
                    ref.result.append(String.format("%d. id-%d name-\"%s\" form - \"%s "
                                    + "форма обучения\"",
                            ref.counter++, group.getId(), group.getName(),
                            group.getFormOfEducation().getName()));
                });
        return ref.result.toString();
    }

    /**
     * Метод дял проверки id в коллекции.
     *
     * @param id ID учебной группы
     * @param name Имя пользователя
     * @param isSuper Уровень доступа
     * @return Найдена ли
     */
    public boolean checkId(int id, String name, boolean isSuper) {
        return storage.stream().filter(group -> isSuper || (group.getUser() != null
                        && group.getUser().equals(name)))
                .map(StudyGroup::getId).toList().contains(id);
    }

    /**
     * Метод поиска учебной группы в коллекции.
     *
     * @param id ID учебной группы
     * @return Найденная по ID учебная группа
     * @throws ServerManagerException Учебная группа не была найдена
     */
    private StudyGroup findId(int id) throws ServerManagerException {
        for (StudyGroup studyGroup : storage) {
            if (studyGroup.getId() == id) {
                return studyGroup;
            }
        }
        throw new ServerManagerException("в коллекции не существует данный <id>");
    }
}
