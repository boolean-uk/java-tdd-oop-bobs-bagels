package com.booleanuk.core;

public class Manager {
    private String name;

    public Manager(String name) {
        this.name = name;
    }

    public boolean setBasketCapacity(Basket basket, int newCapacity) {
        return basket.setCapacity(newCapacity);
    }
}
