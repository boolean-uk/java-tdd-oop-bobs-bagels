package com.booleanuk.core;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.Assertions;
import java.util.List;

public class BasketTest {

    private Inventory inventory;

    public BasketTest() {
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
    void addingABagelPutsItInTheBasket() {
        Basket basket = new Basket(inventory);
        Bagel bagel = new Bagel("BGLO", "Bagel", "Onion", 0.49);
        basket.add(bagel);
        Assertions.assertEquals(1, basket.size());
    }

    @Test
    void removingABagelRemovesItFromTheBasket() {
        Basket basket = new Basket(inventory);
        Bagel bagel = new Bagel("BGLO", "Bagel", "Onion", 0.49);
        basket.add(bagel);

        basket.remove("BGLO");
        Assertions.assertEquals(0, basket.size());
    }

    
    @Test
    void removingAnItemThatIsNotInTheBasketFails() {
        Basket basket = new Basket(inventory);
        Bagel onionBagel = new Bagel("BGLO", "Bagel", "Onion", 0.49);
        basket.add(onionBagel);
        Assertions.assertFalse(basket.remove("BGLP"));
    }
    
    @Test
    void cannotAddItemsBeyondCapacity() {
        Basket basket = new Basket(inventory);

        for (int i = 0; i < basket.getCapacity(); i++) {
            basket.add(new Bagel("BGLO", "Bagel", "Onion", 0.49));
        }
        Assertions.assertFalse(basket.add(new Bagel("BGLP", "Bagel", "Plain", 0.39)));
    }

    @Test
    void basketIsFullWhenCapacityIsReached() {
        Basket basket = new Basket(inventory);
        // use isFull()
        Assertions.assertFalse(basket.isFull());
        for (int i = 0; i < basket.getCapacity(); i++) {
            basket.add(new Bagel("BGLO", "Bagel", "Onion", 0.49));
        }
        Assertions.assertTrue(basket.isFull());
    }

    @Test
    void managerCanIncreaseBasketCapacity() {
        Basket basket = new Basket(inventory);
        Manager manager = new Manager("Bob");

        for (int i = 0; i < basket.getCapacity(); i++) {
            basket.add(new Bagel("BGLO", "Bagel", "Onion", 0.49));
        }

        manager.setBasketCapacity(basket, 15);
        Assertions.assertTrue(basket.add(new Bagel("BGLP", "Bagel", "Plain", 0.39)));
    }

    @Test
    void cannotShrinkBasketBelowNumberOfItemsInIt() {
        Basket basket = new Basket(inventory);
        Manager manager = new Manager("Bob");

        for (int i = 0; i < 4; i++) {
            basket.add(new Bagel("BGLO", "Bagel", "Onion", 0.49));
        }

        Assertions.assertFalse(manager.setBasketCapacity(basket, 2));
    }

    @Test
    void totalCostIsSumOfAllItemPrices() {
        Basket basket = new Basket(inventory);
        basket.add(new Bagel("BGLO", "Bagel", "Onion", 0.49));
        basket.add(new Coffee("COFB", "Coffee", "Black", 0.99));

        Assertions.assertEquals(1.48, basket.totalCost(), 0.001);


    }

    

    @Test
    void basketCannotBeShrunkBelowItsContentsDirectly() {
        Basket basket = new Basket(inventory);

        for (int i = 0; i < 4; i++) {
            basket.add(new Bagel("BGLO", "Bagel", "Onion", 0.49));
        }

        Assertions.assertFalse(basket.setCapacity(2));
        Assertions.assertTrue(basket.add(new Bagel("BGLP", "Bagel", "Plain", 0.39)));
    }

    @Test
    void totalCostIncludesFillings() {
        Basket basket = new Basket(inventory);
        Bagel bagel = new Bagel("BGLO", "Bagel", "Onion", 0.49);
        bagel.addFilling(new Filling("FILB", "Filling", "Bacon", 0.12));
        basket.add(bagel);

        Assertions.assertEquals(0.61, basket.totalCost(), 0.001);
    }

    @Test
    void basketRejectsAnItemBobDoesNotStock() {
        Basket basket = new Basket(inventory);
        Assertions.assertFalse(basket.add(new Bagel("BGLZ", "Bagel", "Nonexistent", 0.49)));
    }

    @Test
    void basketAcceptsWhateverItsStockSaysIsStocked() {
        Basket basket = new Basket(new FakeStock("XYZ1"));

        Assertions.assertTrue(basket.add(new Bagel("XYZ1", "Bagel", "Invented", 1.00)));
        }

    private static class FakeStock implements Stock {
        private final String stockedSku;
        FakeStock(String stockedSku) {
            this.stockedSku = stockedSku;
        }

        @Override
        public boolean hasItem(String sku) {
            return stockedSku.equals(sku);
        }


    }

}


