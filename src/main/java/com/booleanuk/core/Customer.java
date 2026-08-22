package com.booleanuk.core;

public class Customer {
    private Basket basket;

    public Customer(){
        this.basket = new Basket();
    }

    public Basket getBasket(){
        return this.basket;
    }
}
