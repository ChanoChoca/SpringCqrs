package com.chanochoca.app.service.queries;

import java.math.BigDecimal;

public class CarsUnderPrice {
    private BigDecimal price;

    public CarsUnderPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
