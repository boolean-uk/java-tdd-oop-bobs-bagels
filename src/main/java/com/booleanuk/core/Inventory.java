package com.booleanuk.core;

import java.util.HashMap;
import java.util.Map;

public class Inventory {

    private Map<String, Item> catalogue;

    public Inventory() {
        catalogue = new HashMap<>();

        catalogue.put("BGLO", new Bagel("BGLO", "Bagel", "Onion", 0.49));
        catalogue.put("BGLP", new Bagel("BGLP", "Bagel", "Plain", 0.39));
        catalogue.put("BGLE", new Bagel("BGLE", "Bagel", "Everything", 0.49));
        catalogue.put("BGLS", new Bagel("BGLS", "Bagel", "Sesame", 0.49));

        catalogue.put("COFB", new Coffee("COFB", "Coffee", "Black", 0.99));
        catalogue.put("COFW", new Coffee("COFW", "Coffee", "White", 1.19));
        catalogue.put("COFC", new Coffee("COFC", "Coffee", "Cappuccino", 1.29));
        catalogue.put("COFL", new Coffee("COFL", "Coffee", "Latte", 1.29));

        catalogue.put("FILB", new Filling("FILB", "Filling", "Bacon", 0.12));
        catalogue.put("FILE", new Filling("FILE", "Filling", "Egg", 0.12));
        catalogue.put("FILC", new Filling("FILC", "Filling", "Cheese", 0.12));
        catalogue.put("FILX", new Filling("FILX", "Filling", "Cream Cheese", 0.12));
        catalogue.put("FILS", new Filling("FILS", "Filling", "Smoked Salmon", 0.12));
        catalogue.put("FILH", new Filling("FILH", "Filling", "Ham", 0.12));
    }

    public boolean has(String sku) {
        return catalogue.containsKey(sku);
    }

    public double priceOf(String sku) {
        return catalogue.get(sku).getPrice();
    }

    public Bagel createBagel(String sku) {
        Item template = catalogue.get(sku);
        if (!(template instanceof Bagel)) {
            return null;
        }
        return new Bagel(template.getSku(), template.getName(),
                         template.getVariant(), template.getPrice());
    }

    public Coffee createCoffee(String sku) {
        Item template = catalogue.get(sku);
        if (!(template instanceof Coffee)) {
            return null;
        }
        return new Coffee(template.getSku(), template.getName(),
                          template.getVariant(), template.getPrice());
    }

    public Filling createFilling(String sku) {
        Item template = catalogue.get(sku);
        if (!(template instanceof Filling)) {
            return null;
        }
        return new Filling(template.getSku(), template.getName(),
                           template.getVariant(), template.getPrice());
    }
}
