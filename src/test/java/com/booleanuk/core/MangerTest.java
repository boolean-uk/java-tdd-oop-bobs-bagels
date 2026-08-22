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
        Manger.changeBasketSize(15);
        Assertions.assertEquals(15, m.getMaxSize());
    }
}
