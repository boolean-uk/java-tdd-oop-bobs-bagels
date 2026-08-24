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
        Assertions.assertEquals(1, bag.getSize());
        Filling fill = new Filling("FILB");
        bag.addFilling(fill);
        Assertions.assertEquals(2, bag.getSize());
    }

    @Test
    public void removeFillingTest() throws Exception{
        Bagel bag = new Bagel("BGLO");
        Filling fill = new Filling("FILB");
        bag.addFilling(fill);
        Assertions.assertEquals(2, bag.getSize());
        bag.removeFIlling("FILB");
        Assertions.assertEquals(1, bag.getSize());
    }
	
}
