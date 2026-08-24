package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class InventoryTest {
    Inventory inventory;

    @BeforeEach
    public void InventoryTest() {
        this.inventory = new Inventory();
    }

    @Test
    public void hasItem_ShouldReturnTrueIfItemExists_successfully() {
        Item item1 = (new Bagel("BGLO", 0.49f, "Bagel", "Onion"));
        Item item2 = (new Bagel("BGLO", 0.49f, "Djur", "Onion"));

        this.inventory.addItem(item1);

        Assertions.assertEquals(1, this.inventory.getStock().size());
        Assertions.assertTrue(this.inventory.hasItem(item1.getSku()));

        this.inventory.addItem(item2);

        Assertions.assertEquals(1, this.inventory.getStock().size());
        Assertions.assertTrue(this.inventory.hasItem(item2.getSku()));
    }

    @Test
    public void hasItem_ShouldReturnFalseIfItemDoesNotExists_successfully() {
        Item item1 = (new Bagel("BGLO", 0.49f, "Bagel", "Onion"));
        Item item2 = (new Bagel("APA", 0.49f, "ANIMAL", "Onion"));

        this.inventory.addItem(item1);

        Assertions.assertFalse(this.inventory.hasItem(item2.getSku()));
    }
}
