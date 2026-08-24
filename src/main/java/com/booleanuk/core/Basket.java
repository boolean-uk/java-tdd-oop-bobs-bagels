package com.booleanuk.core;

import java.util.List;
import java.util.ArrayList;

public class Basket {

    private List<Item> items;
    private int capacity;
    private Stock stock;

    public Basket(Stock stock) {
        this.stock = stock;
        items = new ArrayList<>();
        capacity = 10; // Example capacity, can be adjusted
    }

    public boolean setCapacity(int newCapacity) {
        if (newCapacity < items.size()) {
            return false;
        }
        this.capacity = newCapacity;
        return true;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean add(Item item) {
        if (isFull()) {
            
            return false;
        }
        if (!stock.hasItem(item.getSku())) {
            return false;
        }
        items.add(item);
        return true;
    }

    public int size() {
        return items.size();
    }

    public boolean remove(String sku) {
        Item itemToRemove = null;
        
        for (Item item : items) {
            if (item.getSku().equals(sku)) {
                itemToRemove = item;
                break;
            }
        }
        if (itemToRemove != null) {
            items.remove(itemToRemove);
            return true;
        }
        return false;

    }

    public boolean isFull() {
        return items.size() >= capacity;
    }

    public double totalCost() {
        double total = 0.0;
        for (Item item : items) {
            total += item.getPrice();
        }
        return total;
    }

    
}
