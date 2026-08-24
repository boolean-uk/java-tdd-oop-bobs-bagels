package com.booleanuk.core;

public class Customer {
    private Basket basket;

    public Customer(Inventory inventory){
        this.basket = new Basket(inventory);
    }

    public Basket getBasket(){
        return this.basket;
    }
}
