package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MangerTest {
    private Manger m;

    public MangerTest(){
        this.m = new Manger();
    }

    @Test
    public void changeBasketSizeTest(){
        Manger.changeBasketSize(35);
        Assertions.assertEquals(35, m.getMaxSize());
    }
}
