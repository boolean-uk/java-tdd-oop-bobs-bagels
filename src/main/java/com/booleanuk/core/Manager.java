package com.booleanuk.core;

import java.util.List;
import java.util.NoSuchElementException;

public class Manager extends User {
    private Inventory inventory;

    public Manager(int id, String name, Inventory inventory) {
        super(id, name);
        this.inventory = inventory;
    }

    public void updateAllBasketCapacities(List <Basket> baskets, int size) {
        if (baskets.isEmpty()) {
            throw new NoSuchElementException("There are not baskets.");
        }

        for (Basket basket : baskets) {
            basket.updateMaximumBasketCapacity(size);
        }
    }

    public void addItemToInventory(Item item) {
        this.inventory.addItem(item);
    }
}
