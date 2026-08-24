package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ManagerTest {

    Customer customer;
    Manager manager;
    Inventory inventory;
    Basket basket;

    @BeforeEach
    public void BasketTest() {
        this.inventory = new Inventory();
        this.manager = new Manager(2, "Bob", this.inventory);
    }

    @Test
    public void a_b_c() throws Exception {
        Bagel bagel = new Bagel("SKU", 0.22f, "Filling", "Bagel");

        manager.addItemToInventory(bagel);

        Item inventoryBagel = inventory.getItemBySku("SKU");

        Assertions.assertEquals("SKU", inventoryBagel.getSku());
        Assertions.assertEquals(1, inventory.getStock().size());
    }

}
