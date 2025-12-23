package com.chanochoca.app.service;

import com.chanochoca.app.persistence.master.CarWriteRepository;
import com.chanochoca.app.persistence.model.Car;
import com.chanochoca.app.projection.CarProjection;
import com.chanochoca.app.service.commands.CreateCarCommand;
import com.chanochoca.app.service.commands.UpdateCarPriceCommand;

public class CarCommandServiceImpl implements CarCommandService {
    private final CarWriteRepository repository;
    private final CarProjection projection;
    private static long idGenerator = 0;

    public CarCommandServiceImpl(CarWriteRepository repository, CarProjection projection) {
        this.repository = repository;
        this.projection = projection;
    }

    @Override
    public void handleCreateCarCommand(CreateCarCommand createCarCommand) {
        Car car = new Car();
        car.setId(++idGenerator);
        car.setColor(createCarCommand.getColor());
        car.setBrand(createCarCommand.getBrand());
        car.setPrice(createCarCommand.getPrice());
        repository.save(car);
    }

    @Override
    public void handleUpdateCarPriceCommand(UpdateCarPriceCommand cmd) {
        Car car = repository.findById(cmd.getId())
            .orElseThrow(() -> new IllegalArgumentException("Car not found"));

        car.setPrice(cmd.getPrice());
        repository.update(car);
        projection.project(car);
    }
}
