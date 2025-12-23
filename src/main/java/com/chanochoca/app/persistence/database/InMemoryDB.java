package com.chanochoca.app.persistence.database;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
public class InMemoryDB<K, T> implements InitializingBean {
    private Map<K, T> store;

    @Override
    public void afterPropertiesSet() {
        store = new ConcurrentHashMap<>();
    }

    public Map<K, T> getStore() {
        return store;
    }
}
