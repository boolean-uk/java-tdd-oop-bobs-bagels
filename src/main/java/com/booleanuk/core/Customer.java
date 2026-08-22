package com.booleanuk.core;

public class Customer extends User {
 private Basket basket;

 public Customer (int id, String name) {
     super(id, name);
     this.basket = new Basket();
}
    public Basket getBasket() {
        return this.basket;
    }
}
