package com.booleanuk.core.item_types;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class CoffeeTest {

    @Test
    void throwsWhenSkuIsValidButNotACoffee() {
        Exception exception = assertThrows(Exception.class, () -> new Coffee("BGLO"));
        assertEquals("Must be a valid coffee SKU!", exception.getMessage());
    }
	
}