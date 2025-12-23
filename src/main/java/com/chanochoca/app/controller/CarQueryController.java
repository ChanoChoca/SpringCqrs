package com.chanochoca.app.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.chanochoca.app.persistence.replica.dto.CarBrandColorDTO;
import com.chanochoca.app.persistence.replica.dto.CarIdColorDTO;
import com.chanochoca.app.service.CarQueryServiceImpl;
import com.chanochoca.app.service.queries.CarsByBrand;
import com.chanochoca.app.service.queries.CarsUnderPrice;

@RestController
@RequestMapping("/cars")
@ConditionalOnProperty(name="car.api.write.enable", havingValue = "true")
public class CarQueryController {
    private final CarQueryServiceImpl service;

    public CarQueryController(CarQueryServiceImpl service) {
        this.service = service;
    }

    @GetMapping("/brand/{brand}")
    @ResponseStatus()
    public List<CarIdColorDTO> retrieveCardByBrandQuery(@PathVariable String brand) {
        return service.findAllCarIdColorByBrand(new CarsByBrand(brand));
    }

    @GetMapping("/price-under/{referencePrice}")
    @ResponseStatus()
    public List<CarBrandColorDTO> retrieveCardUnderPriceQuery(@PathVariable BigDecimal referencePrice) {
        return service.findAllCarBrandColorUnderPrice(new CarsUnderPrice(referencePrice));
    }
}
