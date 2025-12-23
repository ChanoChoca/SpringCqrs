package com.chanochoca.app.projection;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.chanochoca.app.persistence.database.InMemoryDB;
import com.chanochoca.app.persistence.model.Car;

@Component
public class CarProjection {
    private final InMemoryDB<Long, Car> replicaDb;

    public CarProjection(@Qualifier("replicaDb") InMemoryDB<Long, Car> replicaDb) {
        this.replicaDb = replicaDb;
    }

    public void project(Car car) {
        replicaDb.getStore().put(car.getId(), car);
    }
}
