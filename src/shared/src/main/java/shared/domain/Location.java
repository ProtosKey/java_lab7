package shared.domain;

import java.io.Serializable;
import java.util.Objects;

/**
 * Location {@link Location}.
 */
public class Location implements Serializable {
    private float xvalue;
    private float yvalue;
    private float zvalue;

    /**
     * Стандартный конструктор.
     */
    public Location() {
    }

    /**
     * Сеттер для поля.
     *
     * @param xvalue Новое значение поля x
     */
    public void setXvalue(float xvalue) {
        this.xvalue = xvalue;
    }

    /**
     * Сеттер для поля.
     *
     * @param yvalue Новое значение поля y
     */
    public void setYvalue(float yvalue) {
        this.yvalue = yvalue;
    }

    /**
     * Сеттер для поля.
     *
     * @param zvalue Новое значение поля z
     */
    public void setZvalue(float zvalue) {
        this.zvalue = zvalue;
    }

    /**
     * Геттер для поля.
     *
     * @return Значение поля
     */
    public float getXvalue() {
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

    /**
     * Геттер для поля.
     *
     * @return Значение поля
     */
    public float getZvalue() {
        return zvalue;
    }

    @Override
    public String toString() {
        return "Location{"
                + "x=" + xvalue
                + ", y=" + yvalue
                + ", z=" + zvalue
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
        final Location location = (Location) o;
        return Float.compare(location.xvalue, xvalue) == 0
                && Float.compare(location.yvalue, yvalue) == 0
                && Float.compare(location.zvalue, zvalue) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(xvalue, yvalue, zvalue);
    }
}
