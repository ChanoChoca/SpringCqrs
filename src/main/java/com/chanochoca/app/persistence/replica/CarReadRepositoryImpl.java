package com.chanochoca.app.persistence.replica;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;

import com.chanochoca.app.persistence.database.InMemoryDB;
import com.chanochoca.app.persistence.model.Car;
import com.chanochoca.app.persistence.replica.dto.CarBrandColorDTO;
import com.chanochoca.app.persistence.replica.dto.CarIdColorDTO;

public class CarReadRepositoryImpl implements CarReadRepository {
    private InMemoryDB<Long, Car> replicaDb;

    public CarReadRepositoryImpl(@Qualifier("replicaDb") InMemoryDB<Long, Car> replicaDb) {
        this.replicaDb = replicaDb;
    }

    @Override
    public List<CarIdColorDTO> findAllCarIdColorByBrand(String brand) {
        return replicaDb.getStore().values().stream()
                .filter(c -> brand.equals(c.getBrand()))
                .map(c -> new CarIdColorDTO(c.getId(), c.getColor()))
                .toList();
    }

    @Override
    public List<CarBrandColorDTO> findAllCarBrandColorUnderPrice(BigDecimal referencePrice) {
        return replicaDb.getStore().values().stream()
                .filter(c -> c.getPrice().compareTo(referencePrice) < 0)
                .map(c -> new CarBrandColorDTO(c.getBrand(), c.getColor()))
                .toList();
    }
}
