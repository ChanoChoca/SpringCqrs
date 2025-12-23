package com.chanochoca.app.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.chanochoca.app.persistence.database.InMemoryDB;
import com.chanochoca.app.persistence.model.Car;

@Configuration
public class DatabaseConfig {
    @Bean("masterDb")
    public InMemoryDB<Long, Car> masterDb() {
        return new InMemoryDB<>();
    }

    @Bean("replicaDb")
    public InMemoryDB<Long, Car> replicaDb() {
        return new InMemoryDB<>();
    }
}
