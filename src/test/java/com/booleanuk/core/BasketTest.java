package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BasketTest {

    Basket basket;
    Customer customer;
    Inventory inventory;

    @BeforeEach
    public void BasketTest() {
        this.basket = new Basket();
        this.customer = new Customer();
        this.inventory = new Inventory();
    }

    @Test
    public void addItemToBasket_shouldAddItemToBasket_successfully() {

        Item bagel = inventory.getItemBySku("BGLO");

        basket.addItemToBasket(bagel);

        Assertions.assertEquals(1, basket.getAllItems().size());
    }
}
