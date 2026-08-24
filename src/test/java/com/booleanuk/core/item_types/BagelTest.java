package com.booleanuk.core.item_types;


import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Assertions;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class BagelTest{

	@Test
    void throwsWhenSkuIsValidButNotABagel() {
        Exception exception = assertThrows(Exception.class, () -> new Bagel("COFB"));
        assertEquals("Must be a valid bagel SKU!", exception.getMessage());
    }

    @Test
    public void getSize_addFillingTest() throws Exception{
        Bagel bag = new Bagel("BGLO");
        Assertions.assertEquals(0, bag.getSize());
        bag.addFilling("FILB");
        Assertions.assertEquals(1, bag.getSize());
    }

    @Test
    public void removeFillingTest() throws Exception{
        Bagel bag = new Bagel("BGLO");
        bag.addFilling("FILB");
        Assertions.assertEquals(1, bag.getSize());
        bag.removeFIlling("FILB");
        Assertions.assertEquals(0, bag.getSize());
    }

    @Test
    public void getPriceTest() throws Exception{
        Bagel bag = new Bagel("BGLO"); //0.49
        bag.addFilling("FILB"); // 0.12
        Assertions.assertEquals(0.61, bag.getPrice(), 0.0001);
    }
	
}
