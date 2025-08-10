package com.booleanuk.core;

public class Bagel {
    private String type;
    private float price;

    public Bagel(String type, float price){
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
