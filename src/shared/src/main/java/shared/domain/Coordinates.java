package shared.domain;

import java.io.Serializable;
import java.util.Objects;

/**
 * Coordinates {@link Coordinates}.
 */
public class Coordinates implements Serializable {
    private Integer xvalue;
    private float yvalue;

    /**
     * Стандартный конструктор.
     */
    public Coordinates() {
    }

    /**
     * Сеттер поля.
     *
     * @param xvalue Новое значение поля
     */
    public void setXvalue(Integer xvalue) {
        this.xvalue = xvalue;
    }

    /**
     * Сеттер поля.
     *
     * @param yvalue Новое значение поле
     */
    public void setYvalue(float yvalue) {
        this.yvalue = yvalue;
    }

    /**
     * Геттер для поля.
     *
     * @return Значение поля
     */
    public Integer getXvalue() {
        return xvalue;
    }

    /**
     * Геттер для поля.
     *
     * @return Значение поля
     */
    public float getYvalue() {
        return yvalue;
    }

    @Override
    public String toString() {
        return "Coordinates{"
                + "xvalue=" + xvalue
                + ", yvalue=" + yvalue
                + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        final Coordinates that = (Coordinates) o;
        return Float.compare(that.yvalue, yvalue) == 0 && Objects.equals(xvalue, that.xvalue);
    }

    @Override
    public int hashCode() {
        return Objects.hash(xvalue, yvalue);
    }
}
