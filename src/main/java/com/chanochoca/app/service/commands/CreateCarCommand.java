package com.chanochoca.app.service.commands;

import java.math.BigDecimal;

public class CreateCarCommand {
    private String brand;
    private String color;
    private BigDecimal price;
    
    public String getBrand() {
        return brand;
    }
    public String getColor() {
        return color;
    }
    public BigDecimal getPrice() {
        return price;
    }
}
