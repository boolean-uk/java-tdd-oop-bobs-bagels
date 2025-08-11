package com.booleanuk.core;

public class BasketItem {
    private Item item;
    private int quantity;
    private String sku;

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
        return item.getSku();
    }

    public float getTotalCost(PriceList priceList){
        return priceList.getPrice(item.getSku())*quantity;
    }
}
