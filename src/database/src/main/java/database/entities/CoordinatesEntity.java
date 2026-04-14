package database.entities;

/**
 * Entity-объект для координат.
 *
 * @author rinat
 */
public class CoordinatesEntity {
    private Integer xvalue;
    private float yvalue;

    /**
     * Геттер для поля.
     *
     * @return X координата
     */
    public Integer getXvalue() {
        return xvalue;
    }

    /**
     * Сеттер для поля.
     *
     * @param xvalue X координата
     */
    public void setXvalue(Integer xvalue) {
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
}
