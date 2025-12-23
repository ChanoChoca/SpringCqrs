package com.chanochoca.app.persistence.master;

import java.util.Optional;

import com.chanochoca.app.persistence.model.Car;

public interface CarWriteRepository {
    void save(Car car);
    void update(Car car);
    Optional<Car> findById(Long id);
}
