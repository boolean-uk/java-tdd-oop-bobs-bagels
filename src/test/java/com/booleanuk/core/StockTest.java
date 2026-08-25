package com.booleanuk.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Assertions;

import com.booleanuk.core.item_types.Bagel;

public class StockTest {
    
    private Stock stock;
    private Inventory inventory;
    private Basket b;

    public class MiniStock implements Stock{
        private String sku;

        public MiniStock(String sku){
            this.sku = sku;
        }

        @Override
        public boolean hasItem(String sku){
            return this.sku == sku;
        }

        @Override
        public float getPrice(String sku){
            return 0.49f;
        }

        @Override
        public String getVarient(String sku){
            return "Bagel";
        }

        @Override
        public String getName(String sku){
            return "Whole Wheat";
        }

        @Override
        public int getDiscountCondition(String sku){
            return 4;
        }

        @Override
        public float getDiscount(String sku){
            return -0.15f;
        }
    }

    public StockTest(){
        this.stock = new MiniStock("BGLW");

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

        this.b = new Basket(stock);
    }

    @Test
    public void stockTest() throws Exception{
        Bagel bag = new Bagel("BGLW", this.stock);
        b.addBagel(bag);
        Assertions.assertEquals("BGLW Whole Wheat Bagel", b.toString());
    }

    @Test
    void throwsSKUinvalid() throws Exception{
        assertThrows(NullPointerException.class, () -> new Bagel("BGLW", this.inventory));

        Exception exception = assertThrows(Exception.class, () -> b.addFilling("FILB"));
		assertEquals("Not a valid SKU", exception.getMessage());
    }
}
