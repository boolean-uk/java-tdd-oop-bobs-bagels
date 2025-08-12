package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BasketTest{
    @Test
    public void ShouldAddDifferentItemsToBasket() {
        PriceList prices = new PriceList();
        Inventory inventory = new Inventory();
        Basket basket = new Basket(5, prices, inventory);

        Item bagel = new Bagel("Onion", "BGLO");
        Item coffee = new Coffee("Black", "COFB");

        Assertions.assertTrue(basket.addItem(bagel, 1));
        Assertions.assertTrue(basket.addItem(coffee, 2));
        Assertions.assertEquals(2, basket.getBasketList().size());
        Assertions.assertTrue(basket.itemInList(bagel));
        Assertions.assertTrue(basket.itemInList(coffee));
        Assertions.assertTrue(basket.getBasketList().containsKey(bagel.getSku()));
        Assertions.assertTrue(basket.getBasketList().containsKey(coffee.getSku()));

    }

    @Test
    public void shouldRemoveExistingItem() {
        PriceList prices = new PriceList();
        Inventory inventory = new Inventory();
        Basket basket = new Basket(5, prices, inventory);
        Item bagel = new Bagel("Onion", "BGLO");
        Item bagel2 = new Bagel("Plain", "BGLP");
        basket.addItem(bagel, 1);

        Assertions.assertFalse(basket.removeItem(bagel2));
        Assertions.assertTrue(basket.removeItem(bagel));
        Assertions.assertTrue(basket.getBasketList().isEmpty());

        basket.addItem(bagel, 2);

        Assertions.assertTrue(basket.removeItem(bagel));
        Assertions.assertEquals(1, basket.getBasketList().get("BGLO").getQuantity());

    }

    @Test
    public void ShouldAddFilling() {
        Bagel bagel = new Bagel("Onion", "BGLO");
        Filling filling = new Filling("Bacon", "FILB");

        Assertions.assertTrue(bagel.setFilling(filling));
        Assertions.assertTrue(bagel.gotFilling());
        Assertions.assertEquals("FILB", bagel.getFillingSku());
    }

    @Test
    public void ShouldAddSameItemToBasket(){
        PriceList prices = new PriceList();
        Inventory inventory = new Inventory();
        Basket basket = new Basket(5, prices, inventory);

        Bagel bagel = new Bagel("Onion", "BGLO");
        Filling filling = new Filling("Bacon", "FILB");
        bagel.setFilling(filling);

        basket.addItem(bagel,1);
        Assertions.assertTrue(basket.addItem(bagel,1));
        Assertions.assertEquals(2, basket.getBasketList().get("BGLO-FILB").getQuantity());
    }

    @Test
    public void ShouldTellIfItemIsInList(){
        PriceList prices = new PriceList();
        Inventory inventory = new Inventory();
        Basket basket = new Basket(5, prices, inventory);

        Item bagel = new Bagel("Onion", "BGLO");
        Bagel bagel2 = new Bagel("Onion", "BGLO");
        Coffee coffee = new Coffee("Black", "COFB");
        Filling filling = new Filling("Bacon", "FILB");

        bagel2.setFilling(filling);

        basket.addItem(bagel, 1);
        basket.addItem(coffee, 1);

        Assertions.assertTrue(basket.itemInList(bagel));
        Assertions.assertTrue(basket.itemInList(coffee));
        Assertions.assertFalse(basket.itemInList(bagel2));

        basket.addItem(bagel2, 1);

        Assertions.assertTrue(basket.itemInList(bagel2));
    }

    @Test
    public void ShouldWarnWhenBasketIsFull() {
        PriceList prices = new PriceList();
        Inventory inventory = new Inventory();
        Basket basket = new Basket(2, prices, inventory);
        Item bagel = new Bagel("Onion", "BGLO");
        Item bagel2 = new Bagel("Plain", "BGLP");

        Assertions.assertFalse(basket.isFull());

        basket.addItem(bagel, 1);

        Assertions.assertFalse(basket.isFull());

        basket.addItem(bagel2, 1);

        Assertions.assertTrue(basket.isFull());

    }

    @Test
    public void ShouldChangeCapacity() {
        PriceList prices = new PriceList();
        Inventory inventory = new Inventory();
        Basket basket = new Basket(2, prices, inventory);

        Assertions.assertTrue(basket.setCapacity(4, "Manager"));
        Assertions.assertFalse(basket.setCapacity(4, "Customer"));
        Assertions.assertFalse(basket.setCapacity(-2, "Manager"));
    }

    @Test
    public void ShouldGetPriceOfItem(){
        PriceList prices = new PriceList();
        prices.setPrice("BGLO", 0.49f);
        prices.setPrice("FILB", 0.12f);

        Bagel bagel = new Bagel("Onion", "BGLO");
        Filling filling = new Filling("Bacon", "FILB");

        Assertions.assertEquals(0.49f, bagel.getTotalCost(prices));

        bagel.setFilling(filling);
        Assertions.assertEquals(0.61f, bagel.getTotalCost(prices));
    }

    @Test
    public void ShouldCalculateTotalCost() {
        PriceList prices = new PriceList();
        Inventory inventory = new Inventory();
        Basket basket = new Basket(5, prices, inventory);

        Item bagel = new Bagel("Onion", "BGLO");
        Bagel bagel2 = new Bagel("Plain", "BGLP");
        Filling filling = new Filling("Bacon", "FILB");

        prices.setPrice("BGLO", 0.49f);
        prices.setPrice("BGLP", 0.39f);
        prices.setPrice("FILB", 0.12f);

        bagel2.setFilling(filling);

        Assertions.assertEquals(0, basket.getTotalCost());

        basket.addItem(bagel, 1);
        basket.addItem(bagel2, 2);

        Assertions.assertEquals(1.51f, basket.getTotalCost());
    }

    @Test
    public void ShouldCheckIfItemIsInInventory() {
        PriceList prices = new PriceList();
        Inventory inventory = new Inventory();
        Basket basket = new Basket(2, prices, inventory);

        Item bagel = new Bagel("Onion", "BGLO");
        Item bagel2 = new Bagel("Plain", "BGLP");

        inventory.addItem(bagel);

        Assertions.assertFalse(basket.isInInventory(bagel2));
        Assertions.assertTrue(basket.isInInventory(bagel));
    }
}