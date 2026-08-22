package com.booleanuk.core;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Assertions;

import org.junit.jupiter.api.Test;

public class ItemTest {
    
    @Test
    void throwsWhenSkuDoesNotExistAtAll() {
        assertThrows(NullPointerException.class, () -> new Item("ZZZZ"));
    }

    @Test
    public void getPriceTest(){
        Item i = new Item("COFB");
        Assertions.assertEquals(0.99, i.getPrice(), 0.0001);
    }

    @Test
    public void getSKUTest(){
        Item i = new Item("COFB");
        Assertions.assertEquals("COFB", i.getSKU());
    }
    
    @Test
    public void getVarientTest(){
        Item i = new Item("COFB");
        Assertions.assertEquals("Coffee", i.getVarient());
    }
    
    @Test
    public void getNameTest(){
        Item i = new Item("COFB");
        Assertions.assertEquals("Black", i.getName());
    }
}
