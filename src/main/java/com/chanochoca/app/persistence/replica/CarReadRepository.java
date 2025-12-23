package com.chanochoca.app.persistence.replica;

import java.math.BigDecimal;
import java.util.List;

import com.chanochoca.app.persistence.replica.dto.CarBrandColorDTO;
import com.chanochoca.app.persistence.replica.dto.CarIdColorDTO;

public interface CarReadRepository {
    List<CarIdColorDTO> findAllCarIdColorByBrand(String brand);
    List<CarBrandColorDTO> findAllCarBrandColorUnderPrice(BigDecimal referencePrice);
}
