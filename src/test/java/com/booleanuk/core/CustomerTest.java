package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CustomerTest {
    private Customer c;

    public CustomerTest(){
        this.c = new Customer();
    }

    @Test
    public void getBasketTest(){
        Assertions.assertInstanceOf(Basket.class, c.getBasket());
    }
    
}
