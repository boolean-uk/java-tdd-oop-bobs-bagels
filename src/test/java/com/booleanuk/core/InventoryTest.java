package com.booleanuk.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InventoryTest {

    @Test
    void plainBagelCostsThirtyNinePence() {
        Inventory inventory = new Inventory();

        assertEquals(0.39, inventory.priceOf("BGLP"), 0.001);
        //assertEquals(0.0, inventory.priceOf("BGLZ"), 0.001);

    }


}
