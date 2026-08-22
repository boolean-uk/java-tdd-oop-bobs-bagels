package com.booleanuk.core.item_types;


import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class BagelTest{

	@Test
    void throwsWhenSkuIsValidButNotABagel() {
        Exception exception = assertThrows(Exception.class, () -> new Bagel("COFB"));
        assertEquals("Must be a valid bagel SKU!", exception.getMessage());
    }
	
}
