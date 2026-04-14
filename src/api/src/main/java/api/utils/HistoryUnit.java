package api.utils;

import java.util.LinkedList;
import java.util.List;

/**
 * Класс для хранения истории с ограниченным размером.
 *
 * @param <T> тип хранимой информации
 * @author rinat
 */
public class HistoryUnit<T> {
    private final int maxSize;
    private final LinkedList<T> history;

    /**
     * Конструктор для создания объектов класса.
     *
     * @param maxSize максимальный размер истории
     */
    public HistoryUnit(int maxSize) {
        this.maxSize = maxSize;
        this.history = new LinkedList<>();
    }

    /**
     * Метод для добавления элементов истории.
     *
     * @param t новый элемент
     */
    public void add(T t) {
        if (history.size() >= maxSize) {
            history.removeFirst();
        }
        history.addLast(t);
    }

    /**
     * Получить список истории.
     *
     * @return список истории
     */
    public List<T> getHistory() {
        return history;
    }

    /**
     * Проверка на то, пустая ли история.
     *
     * @return пустая ли
     */
    public boolean isEmpty() {
        return history.isEmpty();
    }
}
