package com.chanochoca.app.service.commands;

import java.math.BigDecimal;

public class UpdateCarPriceCommand {
    private Long id;
    private BigDecimal price;
    
    public Long getId() {
        return id;
    }
    public BigDecimal getPrice() {
        return price;
    }
}
