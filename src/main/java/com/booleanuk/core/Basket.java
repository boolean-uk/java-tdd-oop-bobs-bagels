package com.booleanuk.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Basket {
    private Map<String, BasketItem> basketList;
    private PriceList priceList;
    private Inventory inventory;
    private int capacity;

    public Basket(int capacity, PriceList priceList, Inventory inventory) {
        this.capacity = capacity;
        this.priceList = priceList;
        this.inventory = inventory;
        this.basketList = new HashMap<String, BasketItem>();
    }

    public boolean addItem(Item item, int quantity) {
        String key = getBasketKey(item);
        if (basketList.containsKey(key)) {
            BasketItem DupItem = basketList.get(key);
            DupItem.setQuantity(DupItem.getQuantity() + quantity);
        } else {
            BasketItem basketItem = new BasketItem(item, quantity);
            basketList.put(key, basketItem);
        }
        return true;
    }

    public boolean removeItem(Item item) {
        String key = getBasketKey(item);

        if(!basketList.containsKey(key)){
            return false;
        }

        int currQuantity = basketList.get(key).getQuantity();

        if(currQuantity > 1){
            basketList.get(key).setQuantity(currQuantity - 1);
        }else{
            basketList.remove(key);
        }
        return true;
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
        if(basketList.containsKey(getBasketKey(item))){
            return true;
        }
        return false;
    }

    public float getTotalCost() {
        float total = 0.0f;
        for(BasketItem item : basketList.values()){
            total+= item.getTotalCost(priceList);
        }
        return total;
    }

    public Map<String, BasketItem> getBasketList() {
        return basketList;
    }

    private String getBasketKey(Item item) {
        if (item instanceof Bagel) {
            return ((Bagel) item).getCombiSku();
        }
        return item.getSku();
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

    public boolean isInInventory(Item item){
        return inventory.getItems().containsKey(item.getSku());
    }
}
