package com.booleanuk.core;

import java.util.List;
import java.util.NoSuchElementException;

public class Manager extends User {

    public Manager(int id, String name) {
        super(id, name);
    }

    public void updateAllBasketCapacities(List <Basket> baskets, int size) {
        if (baskets.isEmpty()) {
            throw new NoSuchElementException("There are not baskets.");
        }

        for (Basket basket : baskets) {
            basket.updateMaximumBasketCapacity(size);
        }
    }
}
