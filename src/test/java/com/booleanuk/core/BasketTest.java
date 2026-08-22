package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BasketTest {
    Customer customer;
    Inventory inventory;

    @BeforeEach
    public void BasketTest() {
        this.customer = new Customer(1, "Leon");
        this.inventory = new Inventory();
    }

    @Test
    public void addItemToBasket_shouldAddItemToBasket_successfully() throws Exception {

        Item bagel = inventory.getItemBySku("BGLO");

        customer.getBasket().addItemToBasket(bagel);

        Assertions.assertEquals(1, customer.getBasket().getAllItems().size());
    }

    @Test
    public void removeBasketItemBySku_shouldRemoveBasketItemFromBasket_successfully() throws Exception {

        Item bagel = inventory.getItemBySku("BGLO");

        customer.getBasket().addItemToBasket(bagel);

        Assertions.assertEquals(1, customer.getBasket().getAllItems().size());

        customer.getBasket().removeBasketItemBySku(bagel.getSku());

        Assertions.assertEquals(0, customer.getBasket().getAllItems().size());
    }
}
