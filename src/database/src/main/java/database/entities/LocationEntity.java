package database.entities;

/**
 * Entity-объект для локации.
 *
 * @author rinat
 */
public class LocationEntity {
    private float xvalue;
    private float yvalue;
    private float zvalue;

    /**
     * Геттер для поля.
     *
     * @return X координата
     */
    public float getXvalue() {
        return xvalue;
    }

    /**
     * Сеттер для поля.
     *
     * @param xvalue X координата
     */
    public void setXvalue(float xvalue) {
        this.xvalue = xvalue;
    }

    /**
     * Геттер для поля.
     *
     * @return Y координата
     */
    public float getYvalue() {
        return yvalue;
    }

    /**
     * Сеттер для поля.
     *
     * @param yvalue Y координата
     */
    public void setYvalue(float yvalue) {
        this.yvalue = yvalue;
    }

    /**
     * Геттер для поля.
     *
     * @return Z координата
     */
    public float getZvalue() {
        return zvalue;
    }

    /**
     * Сеттер для поля.
     *
     * @param zvalue Z координата
     */
    public void setZvalue(float zvalue) {
        this.zvalue = zvalue;
    }
}
