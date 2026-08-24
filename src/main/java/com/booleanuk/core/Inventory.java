package com.booleanuk.core;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory implements Stock{

    private Map<String, Item> catalogue;

    public Inventory(List<Item> items) {
        catalogue = new HashMap<>();

        for (Item item : items) {
            catalogue.put(item.getSku(), item);
        }
    }

    @Override // to show that this is the method im implementing from stock
    public boolean hasItem(String sku) {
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
