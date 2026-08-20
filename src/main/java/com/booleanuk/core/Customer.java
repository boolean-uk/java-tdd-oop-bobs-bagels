package com.booleanuk.core;

public class Customer {
    private Basket basket;

    public Customer(Basket basket){
        this.basket = basket;
    }

    public Basket getBasket(){
        return this.basket;
    }
}
