package database.mappers;

import database.entities.CoordinatesEntity;
import shared.domain.Coordinates;

/**
 * Класс для подготовки или чтения данных с базы данных.
 *
 * @author rinat
 */
public class CoordinatesMapper implements Mapper<Coordinates, CoordinatesEntity> {
    /**
     * Стандартный конструктор.
     */
    public CoordinatesMapper() {
    }

    /**
     * Подготовка данных для базы данных.
     *
     * @param coordinates Domain объект для подготовки
     * @return Entity объект
     */
    @Override
    public CoordinatesEntity mapToDataBase(Coordinates coordinates) {
        final CoordinatesEntity coordinatesEntity = new CoordinatesEntity();
        coordinatesEntity.setXvalue(coordinates.getXvalue());
        coordinatesEntity.setYvalue(coordinates.getYvalue());
        return coordinatesEntity;
    }

    /**
     * Чтение данных с базы данных.
     *
     * @param coordinatesEntity Entity объект для чтения
     * @return Domain объект
     */
    @Override
    public Coordinates mapFromDataBase(CoordinatesEntity coordinatesEntity) {
        final Coordinates coordinates = new Coordinates();
        coordinates.setXvalue(coordinatesEntity.getXvalue());
        coordinates.setYvalue(coordinatesEntity.getYvalue());
        return coordinates;
    }
}
