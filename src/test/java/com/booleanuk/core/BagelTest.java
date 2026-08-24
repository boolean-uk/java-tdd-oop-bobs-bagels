package com.booleanuk.core;

import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.Assertions;

public class BagelTest {

    @Test
    void bagelWithAFillingCostsMoreThanAPlainOne() {
        Bagel bagel = new Bagel("BGLO", "Bagel", "Onion", 0.49);

        bagel.addFilling(new Filling("FILB", "Filling", "Bacon", 0.12));

        Assertions.assertEquals(0.61, bagel.getPrice(), 0.001);
    }
}
