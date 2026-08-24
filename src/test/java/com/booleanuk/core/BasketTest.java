package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

public class BasketTest {
    Customer customer;
    Manager manager;
    Inventory inventory;
    Basket basket;

    @BeforeEach
    public void BasketTest() {

        this.inventory = new Inventory();

        // Bagels
        inventory.addItem(new Bagel("BGLO", 0.49f, "Bagel", "Onion"));
        inventory.addItem(new Bagel("BGLP", 0.39f, "Bagel", "Plain"));
        inventory.addItem(new Bagel("BGLE", 0.49f, "Bagel", "Everything"));
        inventory.addItem(new Bagel("BGLS", 0.49f, "Bagel", "Sesame"));

        // Coffee
        inventory.addItem(new Coffee("COFB", 0.99f, "Coffee", "Black"));
        inventory.addItem(new Coffee("COFW", 1.19f, "Coffee", "White"));
        inventory.addItem(new Coffee("COFC", 1.29f, "Coffee", "Capuccino"));
        inventory.addItem(new Coffee("COFL", 1.29f, "Coffee", "Latte"));

        // Fillings
        inventory.addItem(new Filling("FILB", 0.12f, "Filling", "Bacon"));
        inventory.addItem(new Filling("FILE", 0.12f, "Filling", "Egg"));
        inventory.addItem(new Filling("FILC", 0.12f, "Filling", "Cheese"));
        inventory.addItem(new Filling("FILX", 0.12f, "Filling", "Cream Cheese"));
        inventory.addItem(new Filling("FILS", 0.12f, "Filling", "Smoked Salmon"));
        inventory.addItem(new Filling("FILH", 0.12f, "Filling", "Ham"));


        this.basket = new Basket(this.inventory);
        this.customer = new Customer(1, "Leon", this.basket);
        this.manager = new Manager(2, "Bob", this.inventory);
    }

    @Test
    public void addItemToBasket_shouldAddItemToBasket_successfully() throws Exception {

        Item bagel = inventory.getItemBySku("BGLO");

        customer.getBasket().addItemToBasket(bagel);

        Assertions.assertEquals(1, customer.getBasket().getAllItems().size());
    }

    @Test
    public void addItemToBasket_shouldReceiveMessageWhenBasketIsFull_successfully() throws Exception {

        Item bagel = inventory.getItemBySku("BGLO");

        customer.getBasket().addItemToBasket(bagel);
        customer.getBasket().addItemToBasket(bagel);
        customer.getBasket().addItemToBasket(bagel);
        customer.getBasket().addItemToBasket(bagel);
        customer.getBasket().addItemToBasket(bagel);

        Assertions.assertEquals(5, customer.getBasket().getTotalItemsCount());

        IllegalStateException exception = Assertions.assertThrows(IllegalStateException.class, () -> {
            customer.getBasket().addItemToBasket(bagel);
        });

        Assertions.assertEquals(5, customer.getBasket().getTotalItemsCount());
    }

    @Test
    public void removeBasketItemBySku_shouldRemoveBasketItemFromBasket_successfully() throws Exception {

        Item bagel = inventory.getItemBySku("BGLO");

        customer.getBasket().addItemToBasket(bagel);

        Assertions.assertEquals(1, customer.getBasket().getAllItems().size());

        customer.getBasket().removeBasketItemBySku(bagel.getSku());

        Assertions.assertEquals(0, customer.getBasket().getAllItems().size());
    }

    @Test
    public void removeBasketItemBySku_throwNoSuchElementExceptionWhenItemDoNotExist_successfully() throws Exception {

        Item coffee = new Coffee("BLÄ", 1, "does not exist", "beer");

        NoSuchElementException exception = Assertions.assertThrows(NoSuchElementException.class, () -> {
            customer.getBasket().removeBasketItemBySku(coffee.getSku());;
        });

        Assertions.assertEquals("Basket item with sku " + coffee.getSku() + " not found.", exception.getMessage());
    }

    @Test
    public void updateAllBasketCapacities_shouldUpdateCapacityAsAManager_successfully() {
        Customer customer2 = new Customer(3, "John", this.basket);

        List<Basket> baskets = List.of(customer.getBasket(), customer2.getBasket());
        manager.updateAllBasketCapacities(baskets, 6);

        int customerMaximumCapacity = customer.getBasket().getMaximumCapacity();
        int customer2MaximumCapacity = customer2.getBasket().getMaximumCapacity();

        Assertions.assertEquals(6, customerMaximumCapacity);
        Assertions.assertEquals(6, customer2MaximumCapacity);
    }

    @Test
    public void updateAllBasketCapacities_shouldThrowNoSuchElementException_successfully() {
        List<Basket> baskets = List.of();

        NoSuchElementException exception = Assertions.assertThrows(NoSuchElementException.class, () -> {
            manager.updateAllBasketCapacities(baskets, 6);
        });

        Assertions.assertEquals("There are not baskets.", exception.getMessage());
    }

    @Test
    public void getTotalCost_asACustomerGetCostOfBagelBeforeAddingToBasket_successfully() throws Exception {
        Item bagel = inventory.getItemBySku("BGLO");
        float expectedPrice = 0.49f;

        Assertions.assertEquals(expectedPrice, bagel.getPrice());

        Assertions.assertEquals(0,customer.getBasket().getTotalItemsCount());
    }

    @Test
    public void addFilling_asACustomerIShouldBeAbleToChooseFilling_successfully() throws Exception {
        Bagel bagel = (Bagel) inventory.getItemBySku("BGLO");

        Filling filling = (Filling) inventory.getItemBySku("FILB");
        Filling filling2 = (Filling) inventory.getItemBySku("FILE");

        bagel.addFilling(filling);
        bagel.addFilling(filling2);

        Assertions.assertEquals(2, bagel.getFillings().size());

        List<String> expectedFillings = List.of("FILB", "FILE");

        List<String> selectedFillings = bagel.getFillings()
                .stream()
                .map(Item::getSku)
                .toList();

       Assertions.assertEquals(expectedFillings, selectedFillings);
    }

    @Test
    public void getAllFillings_asACustomerIShouldSeeFillings_successfully() {
        List<Filling> fillings = customer.getAllFillings(inventory);

        long totalFillings = fillings.stream().count();

        Assertions.assertEquals(6, totalFillings);

        for (Filling filling : fillings) {
            Assertions.assertEquals(0.12f, filling.getPrice());
        }
    }

    @Test
    public void addItemToBasket_shouldThrowIllegalArgumentExceptionIfItemDoesNotExistInInventory_successfully() throws Exception {

        Item bagel = new Bagel("abc", 0.1f, "bagel", "garlic");

        IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            customer.getBasket().addItemToBasket(bagel);
        });

        Assertions.assertEquals("Item does not exist in inventory", exception.getMessage());
    }
}
