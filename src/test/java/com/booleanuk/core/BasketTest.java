package com.booleanuk.core;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.Assertions;


public class BasketTest {

    
    
    @Test
    void addingABagelPutsItInTheBasket() {
        Basket basket = new Basket();
        Bagel bagel = new Bagel("BGLO", "Bagel", "Onion", 0.49);
        basket.add(bagel);
        Assertions.assertEquals(1, basket.size());
    }

    @Test
    void removingABagelRemovesItFromTheBasket() {
        Basket basket = new Basket();
        Bagel bagel = new Bagel("BGLO", "Bagel", "Onion", 0.49);
        basket.add(bagel);

        basket.remove("BGLO");
        Assertions.assertEquals(0, basket.size());
    }

    
    @Test
    void removingAnItemThatIsNotInTheBasketFails() {
        Basket basket = new Basket();
        Bagel onionBagel = new Bagel("BGLO", "Bagel", "Onion", 0.49);
        basket.add(onionBagel);
        Assertions.assertFalse(basket.remove("BGLP"));
    }
    
    @Test
    void cannotAddItemsBeyondCapacity() {
        Basket basket = new Basket();

        for (int i = 0; i < basket.getCapacity(); i++) {
            basket.add(new Bagel("BGLO", "Bagel", "Onion", 0.49));
        }
        Assertions.assertFalse(basket.add(new Bagel("BGLP", "Bagel", "Plain", 0.39)));
    }

    @Test
    void basketIsFullWhenCapacityIsReached() {
        Basket basket = new Basket();
        // use isFull()
        Assertions.assertFalse(basket.isFull());
        for (int i = 0; i < basket.getCapacity(); i++) {
            basket.add(new Bagel("BGLO", "Bagel", "Onion", 0.49));
        }
        Assertions.assertTrue(basket.isFull());
    }

    @Test
    void managerCanIncreaseBasketCapacity() {
        Basket basket = new Basket();
        Manager manager = new Manager("Bob");

        for (int i = 0; i < basket.getCapacity(); i++) {
            basket.add(new Bagel("BGLO", "Bagel", "Onion", 0.49));
        }

        manager.setBasketCapacity(basket, 15);
        Assertions.assertTrue(basket.add(new Bagel("BGLP", "Bagel", "Plain", 0.39)));
    }

    @Test
    void cannotShrinkBasketBelowNumberOfItemsInIt() {
        Basket basket = new Basket();
        Manager manager = new Manager("Bob");

        for (int i = 0; i < 4; i++) {
            basket.add(new Bagel("BGLO", "Bagel", "Onion", 0.49));
        }

        Assertions.assertFalse(manager.setBasketCapacity(basket, 2));
    }

    @Test
    void totalCostIsSumOfAllItemPrices() {
        Basket basket = new Basket();
        basket.add(new Bagel("BGLO", "Bagel", "Onion", 0.49));
        basket.add(new Coffee("COFB", "Coffee", "Black", 0.99));

        Assertions.assertEquals(1.48, basket.totalCost(), 0.001);


    }

    

    @Test
    void basketCannotBeShrunkBelowItsContentsDirectly() {
        Basket basket = new Basket();

        for (int i = 0; i < 4; i++) {
            basket.add(new Bagel("BGLO", "Bagel", "Onion", 0.49));
        }

        Assertions.assertFalse(basket.setCapacity(2));
        Assertions.assertTrue(basket.add(new Bagel("BGLP", "Bagel", "Plain", 0.39)));
    }

    @Test
    void totalCostIncludesFillings() {
        Basket basket = new Basket();
        Bagel bagel = new Bagel("BGLO", "Bagel", "Onion", 0.49);
        bagel.addFilling(new Filling("FILB", "Filling", "Bacon", 0.12));
        basket.add(bagel);

        Assertions.assertEquals(0.61, basket.totalCost(), 0.001);
    }
}
