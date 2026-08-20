package com.booleanuk.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Assertions;

public class BasketTest {
    
    void addingABagelPutsItInTheBasket() {
        Basket basket = new Basket();
        Bagel bagel = new Bagel("BGLO", "Bagel", "Onion", 0.49);
        basket.add(bagel);
        Assertions.assertEquals(1, basket.size());
    }
}
