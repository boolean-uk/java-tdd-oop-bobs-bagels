package com.booleanuk.core;

import java.util.ArrayList;
import java.util.List;

public class Basket {
    private List<BasketItem> basketList;
    private int capacity;

    public Basket(int capacity) {
        this.capacity = capacity;
        this.basketList = new ArrayList<>();
    }

    public boolean addItem(BasketItem item) {
        basketList.add(item);
        return true;
    }

    public boolean removeItem(BasketItem item) {
        if(basketList.contains(item)){
            basketList.remove(item);
            return true;
        }
        return false;
    }

    public boolean isFull() {
        int total = 0;
        for(BasketItem item: basketList){
            total+= item.getQuantity();
            if(total>=capacity)
                return true;
        }
        return false;
    }

    public boolean itemInList(BasketItem item) {
        if(basketList.contains(item)){
            return true;
        }
        return false;
    }

    public float getTotalCost() {
        float total = 0.0f;
        for(BasketItem item : basketList){
            total+= item.getTotalCost();
        }
        return total;
    }

    public List<BasketItem> getBasketList() {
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
