package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BasketTest {
    @Test
    public void ShouldAddBagelToBasket() {
        Bagel bagel = new Bagel("Onion", 0.49f);
        BasketItem basketItem = new BasketItem(bagel, 1);
        Basket basket = new Basket(2);

        Bagel bagel2 = new Bagel("Plain", 0.39f);
        BasketItem basketItem2 = new BasketItem(bagel2, 1);

        Assertions.assertTrue(basket.addItem(basketItem));
        Assertions.assertEquals(1, basket.getBasketList().size());
        Assertions.assertTrue(basket.addItem(basketItem2));
        Assertions.assertEquals(2, basket.getBasketList().size());
    }

    @Test
    public void shouldRemoveExistingBagel() {
        Bagel bagel = new Bagel("Onion", 0.49f);
        BasketItem basketItem = new BasketItem(bagel, 1);
        Basket basket = new Basket(2);
        basket.addItem(basketItem);

        Bagel bagel2 = new Bagel("Plain", 0.39f);
        BasketItem basketItem2 = new BasketItem(bagel2, 1);

        Assertions.assertFalse(basket.removeItem(basketItem2));
        Assertions.assertTrue(basket.removeItem(basketItem));
        Assertions.assertEquals(0, basket.getBasketList().size());
        Assertions.assertFalse(basket.removeItem(basketItem));
    }

    @Test
    public void ShouldWarnWhenBasketIsFull() {
        Bagel bagel = new Bagel("Onion", 0.49f);
        BasketItem basketItem = new BasketItem(bagel, 1);

        Bagel bagel2 = new Bagel("Plain", 0.39f);
        BasketItem basketItem2 = new BasketItem(bagel2, 1);

        Basket basket = new Basket(2);
        basket.addItem(basketItem);
        basket.addItem(basketItem2);

        Assertions.assertTrue(basket.isFull());

        basket.removeItem(basketItem2);
        basket.removeItem(basketItem);

        basketItem.setQuantity(2);
        basket.addItem(basketItem);

        Assertions.assertTrue(basket.isFull());
    }

    @Test
    public void ShouldChangeCapacity() {
        Basket basket = new Basket(2);

        Assertions.assertTrue(basket.setCapacity(4, "Manager"));
        Assertions.assertFalse(basket.setCapacity(4, "Customer"));
        Assertions.assertFalse(basket.setCapacity(-2, "Manager"));
    }

    @Test
    public void ShouldCalculateTotalCost() {
        Basket basket = new Basket(2);

        Assertions.assertEquals(0, basket.getTotalCost());

        Bagel bagel = new Bagel("Onion", 0.49f);
        BasketItem basketItem = new BasketItem(bagel, 1);

        Bagel bagel2 = new Bagel("Plain", 0.39f);
        BasketItem basketItem2 = new BasketItem(bagel2, 1);

        basket.addItem(basketItem);
        basket.addItem(basketItem2);

        Assertions.assertEquals(0.88f, basket.getTotalCost());
    }

    @Test
    public void ShouldAddFilling() {
        Bagel bagel = new Bagel("Onion", 0.49f);
        BasketItem basketItem = new BasketItem(bagel, 1);
        Filling filling = new Filling("Bacon", 0.12f);

        Assertions.assertTrue(basketItem.setFilling(filling));
    }

    @Test
    public void ShouldCheckIfItemIsInInventory() {
        Inventory inventory = new Inventory();
    }
}