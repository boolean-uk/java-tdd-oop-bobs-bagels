package com.booleanuk.core;

import com.booleanuk.core.interfaces.Stock;

import java.util.ArrayList;
import java.util.List;

public class Inventory implements Stock {
    private List<Item> stock;

    public Inventory() {
        this.stock = new ArrayList<>();
    }

    public boolean addItem(Item item) {
        if (!hasItem(item.getSku())) {
            this.stock.add(item);
            return true;
        } else {
            return false;
        }
    }

    public List<Item> getStock() {
        return this.stock;
    }

    @Override
    public boolean hasItem(String sku) {
        return this.stock
                .stream()
                .anyMatch(i -> i.getSku().toLowerCase().equals(sku.toLowerCase()));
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
