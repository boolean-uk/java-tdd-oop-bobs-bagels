package com.booleanuk.core;

public class BasketItem {
    private Item item;
    private int quantity;

    public BasketItem(Item item, int quantity){
        this.item = item;
        this.quantity = quantity;
    }

    public Item getItem(){
        return item;
    }

    public int getQuantity(){
        return quantity;
    }

    public boolean setQuantity(int quantity){
        this.quantity = quantity;
        return false;
    }

    public String getSku(){
        if (item instanceof Bagel)
            return ((Bagel) item).getCombiSku();
        return item.getSku();
    }

    public float getTotalCost(PriceList priceList){
        return item.getTotalCost(priceList)*quantity;
    }
}
