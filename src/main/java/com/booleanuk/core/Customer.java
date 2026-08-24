package com.booleanuk.core;

import java.util.List;

public class Customer extends User {
 private Basket basket;

 public Customer (int id, String name, Basket basket) {
     super(id, name);
     this.basket = basket;
}
    public Basket getBasket() {
        return this.basket;
    }

    public List<Filling> getAllFillings(Inventory inventory) {
        return inventory.getAllFillings();
    }
}
