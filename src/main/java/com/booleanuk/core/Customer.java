package com.booleanuk.core;

import java.util.List;

public class Customer extends User {
 private Basket basket;

 public Customer (int id, String name) {
     super(id, name);
     this.basket = new Basket();
}
    public Basket getBasket() {
        return this.basket;
    }

    public List<Filling> getAllFillings(Inventory inventory) {
        return inventory.getAllFillings();
    }
}
