package database.mappers;

import database.entities.LocationEntity;
import shared.domain.Location;

/**
 * Класс для подготовки или чтения данных с базы данных.
 *
 * @author rinat
 */
public class LocationMapper implements Mapper<Location, LocationEntity> {
    /**
     * Стандартный конструктор.
     */
    public LocationMapper() {
    }

    /**
     * Подготовка данных для базы данных.
     *
     * @param location Domain объект для подготовки
     * @return Entity объект
     */
    @Override
    public LocationEntity mapToDataBase(Location location) {
        final LocationEntity locationEntity = new LocationEntity();
        locationEntity.setXvalue(location.getXvalue());
        locationEntity.setYvalue(location.getYvalue());
        locationEntity.setZvalue(location.getZvalue());
        return locationEntity;
    }

    /**
     * Чтение данных с базы данных.
     *
     * @param locationEntity Entity объект для чтения
     * @return Domain объект
     */
    @Override
    public Location mapFromDataBase(LocationEntity locationEntity) {
        final Location location = new Location();
        location.setXvalue(locationEntity.getXvalue());
        location.setYvalue(locationEntity.getYvalue());
        location.setZvalue(locationEntity.getZvalue());
        return location;
    }
}
