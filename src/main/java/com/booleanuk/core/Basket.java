package com.booleanuk.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Basket {
    private Map<String, BasketItem> basketList;
    private int capacity;

    public Basket(int capacity) {
        this.capacity = capacity;
        this.basketList = new HashMap<String, BasketItem>();
    }

    public boolean addItem(BasketItem basketItem) {
        basketList.put(basketItem.getSku(), basketItem);
        return true;
    }

    public boolean removeItem(BasketItem basketItem) {
        if(basketList.containsKey(basketItem.getSku())){
            basketList.remove(basketItem.getSku());
            return true;
        }
        return false;
    }

    public boolean isFull() {
        int total = 0;
        for(BasketItem basketItem: basketList.values()){
            total+= basketItem.getQuantity();
            if(total>=capacity)
                return true;
        }
        return false;
    }

    public boolean itemInList(Item item) {
        if(basketList.containsKey(item.getSku())){
            return true;
        }
        return false;
    }

    public float getTotalCost() {
        float total = 0.0f;
        for(Item item : basketList){
            total+= item.getTotalCost();
        }
        return total;
    }

    public List<Item> getBasketList() {
        return basketList;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean setCapacity(int capacity, String role) {
        if (role == "Manager" && capacity>=0){
            this.capacity = capacity;
            return true;
        }
        return false;
    }
}
