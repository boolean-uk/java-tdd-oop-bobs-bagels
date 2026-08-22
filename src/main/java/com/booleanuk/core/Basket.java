package com.booleanuk.core;

import java.util.ArrayList;
import java.util.List;

public class Basket {
    private List<BasketItem> basketItems;

    public Basket() {
        this.basketItems = new ArrayList<>();
    }

    public void addItemToBasket(Item item) {

    }

    public List<BasketItem> getAllItems() {
        return this.basketItems;
    }
 }
