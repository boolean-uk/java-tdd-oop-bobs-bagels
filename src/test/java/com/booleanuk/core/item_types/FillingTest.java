package com.booleanuk.core.item_types;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import com.booleanuk.core.Inventory;

public class FillingTest {

    private Inventory inventory;

    public FillingTest(){
        this.inventory = new Inventory();
        this.inventory.addEntry("BGLO", 0.49f, "Bagel", "Onion", 6, -0.45f);
        this.inventory.addEntry("BGLP", 0.39f, "Bagel", "Plain", 12, -0.69f);
        this.inventory.addEntry("BGLE", 0.49f, "Bagel", "Everything", 6, -0.45f);
        this.inventory.addEntry("BGLS", 0.49f, "Bagel", "Sesame");
        this.inventory.addEntry("COFB", 0.99f, "Coffee", "Black"); // says there should be a bagel + coffee deal but then the example orders does not show it so skipping...
        this.inventory.addEntry("COFW", 1.19f, "Coffee", "White");
        this.inventory.addEntry("COFC", 1.29f, "Coffee", "Capuccino");
        this.inventory.addEntry("COFL", 1.29f, "Coffee", "Latte");
        this.inventory.addEntry("FILB", 0.12f, "Filling", "Bacon");
        this.inventory.addEntry("FILE", 0.12f, "Filling", "Egg");
        this.inventory.addEntry("FILC", 0.12f, "Filling", "Cheese");
        this.inventory.addEntry("FILX", 0.12f, "Filling", "Cream Cheese");
        this.inventory.addEntry("FILS", 0.12f, "Filling", "Smoked Salmon");
        this.inventory.addEntry("FILH", 0.12f, "Filling", "Ham");

    }
	
	@Test
    void throwsWhenSkuIsValidButNotAFilling() {
        Exception exception = assertThrows(Exception.class, () -> new Filling("BGLO", inventory));
        assertEquals("Must be a valid filling SKU!", exception.getMessage());
    }
}
