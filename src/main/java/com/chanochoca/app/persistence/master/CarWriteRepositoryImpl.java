package com.chanochoca.app.persistence.master;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import com.chanochoca.app.persistence.database.InMemoryDB;
import com.chanochoca.app.persistence.model.Car;

@Repository
public class CarWriteRepositoryImpl implements CarWriteRepository {
    public InMemoryDB<Long, Car> masterDb;

    public CarWriteRepositoryImpl(@Qualifier("masterDb") InMemoryDB<Long, Car> masterDb) {
        this.masterDb = masterDb;
    }

    @Override
    public void save(Car car) {
        masterDb.getStore().put(car.getId(), car);
    }

    @Override
    public void update(Car car) {
        save(car);
    }

    @Override
    public Optional<Car> findById(Long id) {
        return Optional.ofNullable(masterDb.getStore().get(id));
    }
}
