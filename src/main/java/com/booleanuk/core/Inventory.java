package com.booleanuk.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Inventory {
    private Map<String, Item> items;

    public Inventory() {
        this.items = new HashMap<String, Item>();
    }

    public boolean addItem(Item item){
        items.put(item.getSku(), item);
        return false;
    }

    public boolean removeItem(Item item){
        items.remove(item.getSku());
        return false;
    }

    public Map<String, Item> getItems(){
        return items;
    }
}
