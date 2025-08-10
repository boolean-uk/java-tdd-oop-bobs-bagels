package com.booleanuk.core;

public class Filling {
    private String type;
    private float price;

    public Filling(String type, float price) {
        this.type = type;
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public boolean setType(String type) {
        this.type = type;
        return false;
    }

    public float getPrice() {
        return price;
    }

    public boolean setPrice(float price) {
        this.price = price;
        return false;
    }
}
