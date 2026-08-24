package com.booleanuk.core;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.Assertions;

import java.util.List;

class InventoryTest {

    private Inventory inventory;

    public InventoryTest() {
        this.inventory = new Inventory(List.of(
            new Bagel("BGLO", "Bagel", "Onion", 0.49),
            new Bagel("BGLP", "Bagel", "Plain", 0.39),
            new Bagel("BGLE", "Bagel", "Everything", 0.49),
            new Bagel("BGLS", "Bagel", "Sesame", 0.49),

            new Coffee("COFB", "Coffee", "Black", 0.99),
            new Coffee("COFW", "Coffee", "White", 1.19),
            new Coffee("COFC", "Coffee", "Cappuccino", 1.29),
            new Coffee("COFL", "Coffee", "Latte", 1.29),

            new Filling("FILB", "Filling", "Bacon", 0.12),
            new Filling("FILE", "Filling", "Egg", 0.12),
            new Filling("FILC", "Filling", "Cheese", 0.12),
            new Filling("FILX", "Filling", "Cream Cheese", 0.12),
            new Filling("FILS", "Filling", "Smoked Salmon", 0.12),
            new Filling("FILH", "Filling", "Ham", 0.12)
        ));
    }

    @Test
    void inventoryCanBeUsedAsAStock() {
        Stock stock = inventory;

        Assertions.assertTrue(stock.hasItem("BGLP"));
        Assertions.assertFalse(stock.hasItem("BGLZ"));
    }

    @Test
    void plainBagelCostsThirtyNinePence() {
        Assertions.assertEquals(0.39, inventory.priceOf("BGLP"), 0.001);
    }

    @Test
    void baconFillingCostsTwelvePence() {
        Assertions.assertEquals(0.12, inventory.priceOf("FILB"), 0.001);
    }

    @Test
    void cannotCreateABagelBobDoesNotStock() {
        Assertions.assertNull(inventory.createBagel("BGLZ"));
    }

    @Test
    void createsABagelForAStockedSku() {
        Assertions.assertEquals("Onion", inventory.createBagel("BGLO").getVariant());
    }

    @Test
    void willNotHandOutACoffeeAsABagel() {
        Assertions.assertNull(inventory.createBagel("COFB"));
    }

    @Test
    void eachCreatedBagelIsItsOwnObject() {
        Bagel first = inventory.createBagel("BGLO");
        Bagel second = inventory.createBagel("BGLO");
        first.addFilling(inventory.createFilling("FILB"));

        Assertions.assertEquals(0.49, second.getPrice(), 0.001);
    }

    @Test
    void inventoryOnlyStocksWhatItWasGiven() {
        Inventory plainBagelOnly = new Inventory(List.of(new Bagel("BGLP", "Bagel", "Plain", 0.39)));

        Assertions.assertEquals(0.39, plainBagelOnly.priceOf("BGLP"), 0.001);
        Assertions.assertNull(plainBagelOnly.createBagel("BGLO"));
    }

    @Test
    void aDeveloperCanStockAnInventoryWithWhateverTheyChoose() {
        Inventory madeUpShop = new Inventory(List.of(
            new Bagel("XYZ1", "Bagel", "Invented", 1.50),
            new Coffee("XYZ2", "Coffee", "Imaginary", 2.00)
        ));

        Assertions.assertEquals(1.50, madeUpShop.priceOf("XYZ1"), 0.001);
        Assertions.assertFalse(madeUpShop.hasItem("BGLO"));
    }
}
