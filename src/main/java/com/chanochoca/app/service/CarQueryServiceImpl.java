package com.chanochoca.app.service;

import java.util.List;

import com.chanochoca.app.persistence.replica.CarReadRepository;
import com.chanochoca.app.persistence.replica.dto.CarBrandColorDTO;
import com.chanochoca.app.persistence.replica.dto.CarIdColorDTO;
import com.chanochoca.app.service.queries.CarsByBrand;
import com.chanochoca.app.service.queries.CarsUnderPrice;

public class CarQueryServiceImpl implements CarQueryService {
    private final CarReadRepository repository;

    public CarQueryServiceImpl(CarReadRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<CarIdColorDTO> findAllCarIdColorByBrand(CarsByBrand query) {
        return repository.findAllCarIdColorByBrand(query.getBrand());
    }

    @Override
    public List<CarBrandColorDTO> findAllCarBrandColorUnderPrice(CarsUnderPrice query) {
        return repository.findAllCarBrandColorUnderPrice(query.getPrice());
    }
}
