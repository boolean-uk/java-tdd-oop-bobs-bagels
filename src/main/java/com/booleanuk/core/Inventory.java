package com.booleanuk.core;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Item> stock;

    public Inventory() {
        this.stock = new ArrayList<>();

        // Bagels
        stock.add(new Bagel("BGLO", 0.49f, "Bagel", "Onion"));
        stock.add(new Bagel("BGLP", 0.39f, "Bagel", "Plain"));
        stock.add(new Bagel("BGLE", 0.49f, "Bagel", "Everything"));
        stock.add(new Bagel("BGLS", 0.49f, "Bagel", "Sesame"));

        // Coffee
        stock.add(new Coffee("COFB", 0.99f, "Coffee", "Black"));
        stock.add(new Coffee("COFW", 1.19f, "Coffee", "White"));
        stock.add(new Coffee("COFC", 1.29f, "Coffee", "Capuccino"));
        stock.add(new Coffee("COFL", 1.29f, "Coffee", "Latte"));

        // Fillings
        stock.add(new Filling("FILB", 0.12f, "Filling", "Bacon"));
        stock.add(new Filling("FILE", 0.12f, "Filling", "Egg"));
        stock.add(new Filling("FILC", 0.12f, "Filling", "Cheese"));
        stock.add(new Filling("FILX", 0.12f, "Filling", "Cream Cheese"));
        stock.add(new Filling("FILS", 0.12f, "Filling", "Smoked Salmon"));
        stock.add(new Filling("FILH", 0.12f, "Filling", "Ham"));

    }

    public void addItem(Item item) {
        this.stock.add(item);
    }

    public Item getItemBySku(String sku) throws Exception {
        return this.stock
                .stream()
                .filter(i -> i.getSku().toLowerCase().equals(sku.toLowerCase()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Not found"));
    }

    public List<Filling> getAllFillings() {
        List<Filling> fillings = new ArrayList<>();

        for (Item item : this.stock) {
            if (item instanceof Filling) {
                fillings.add((Filling) item);
            }
        }

        return fillings;
    }
}
