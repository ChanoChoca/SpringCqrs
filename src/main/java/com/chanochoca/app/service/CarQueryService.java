package com.chanochoca.app.service;

import java.util.List;

import com.chanochoca.app.persistence.replica.dto.CarBrandColorDTO;
import com.chanochoca.app.persistence.replica.dto.CarIdColorDTO;
import com.chanochoca.app.service.queries.CarsByBrand;
import com.chanochoca.app.service.queries.CarsUnderPrice;

public interface CarQueryService {
    List<CarIdColorDTO> findAllCarIdColorByBrand(CarsByBrand carsByBrand);
    List<CarBrandColorDTO> findAllCarBrandColorUnderPrice(CarsUnderPrice carsUnderPrice);
}
