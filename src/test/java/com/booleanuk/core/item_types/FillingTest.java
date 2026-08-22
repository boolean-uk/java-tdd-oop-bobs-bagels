package com.booleanuk.core.item_types;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class FillingTest {
	
	@Test
    void throwsWhenSkuIsValidButNotAFilling() {
        Exception exception = assertThrows(Exception.class, () -> new Filling("BGLO"));
        assertEquals("Must be a valid filling SKU!", exception.getMessage());
    }
}
