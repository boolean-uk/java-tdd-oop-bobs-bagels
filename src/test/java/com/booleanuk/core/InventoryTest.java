package com.booleanuk.core;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.Assertions;

class InventoryTest {

    @Test
    void plainBagelCostsThirtyNinePence() {
        Inventory inventory = new Inventory();

        Assertions.assertEquals(0.39, inventory.priceOf("BGLP"), 0.001);
    }

    @Test
    void baconFillingCostsTwelvePence() {
        Inventory inventory = new Inventory();

        Assertions.assertEquals(0.12, inventory.priceOf("FILB"), 0.001);
    }

    @Test
    void cannotCreateABagelBobDoesNotStock() {
        Inventory inventory = new Inventory();

        Assertions.assertNull(inventory.createBagel("BGLZ"));
    }

    @Test
    void createsABagelForAStockedSku() {
        Inventory inventory = new Inventory();

        Assertions.assertEquals("Onion", inventory.createBagel("BGLO").getVariant());
    }

    @Test
    void willNotHandOutACoffeeAsABagel() {
        Inventory inventory = new Inventory();

        Assertions.assertNull(inventory.createBagel("COFB"));
    }

    @Test
    void eachCreatedBagelIsItsOwnObject() {
        Inventory inventory = new Inventory();

        Bagel first = inventory.createBagel("BGLO");
        Bagel second = inventory.createBagel("BGLO");
        first.addFilling(inventory.createFilling("FILB"));

        Assertions.assertEquals(0.49, second.getPrice(), 0.001);
    }
}
