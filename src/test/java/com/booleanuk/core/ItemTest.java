package com.booleanuk.core;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Assertions;

import org.junit.jupiter.api.Test;

public class ItemTest {

    private Inventory inventory;

    public ItemTest(){
        this.inventory = new Inventory();
        this.inventory.addEntry("BGLO", 0.49f, "Bagel", "Onion", 6, -0.45f);
        this.inventory.addEntry("BGLP", 0.39f, "Bagel", "Plain", 12, -0.69f);
        this.inventory.addEntry("BGLE", 0.49f, "Bagel", "Everything", 6, -0.45f);
        this.inventory.addEntry("BGLS", 0.49f, "Bagel", "Sesame");
        this.inventory.addEntry("COFB", 0.99f, "Coffee", "Black"); // says there should be a bagel + coffee deal but then the example orders does not show it so skipping...
        this.inventory.addEntry("COFW", 1.19f, "Coffee", "White");
        this.inventory.addEntry("COFC", 1.29f, "Coffee", "Capuccino");
        this.inventory.addEntry("COFL", 1.29f, "Coffee", "Latte");
        this.inventory.addEntry("FILB", 0.12f, "Filling", "Bacon");
        this.inventory.addEntry("FILE", 0.12f, "Filling", "Egg");
        this.inventory.addEntry("FILC", 0.12f, "Filling", "Cheese");
        this.inventory.addEntry("FILX", 0.12f, "Filling", "Cream Cheese");
        this.inventory.addEntry("FILS", 0.12f, "Filling", "Smoked Salmon");
        this.inventory.addEntry("FILH", 0.12f, "Filling", "Ham");

    }
    
    @Test
    void throwsWhenSkuDoesNotExistAtAll() {
        assertThrows(NullPointerException.class, () -> new Item("ZZZZ", inventory));
    }

    @Test
    public void getPriceTest(){
        Item i = new Item("COFB", inventory);
        Assertions.assertEquals(0.99, i.getPrice(), 0.0001);
    }

    @Test
    public void getSKUTest(){
        Item i = new Item("COFB", inventory);
        Assertions.assertEquals("COFB", i.getSKU());
    }
    
    @Test
    public void getVarientTest(){
        Item i = new Item("COFB", inventory);
        Assertions.assertEquals("Coffee", i.getVarient());
    }
    
    @Test
    public void getNameTest(){
        Item i = new Item("COFB", inventory);
        Assertions.assertEquals("Black", i.getName());
    }
}
