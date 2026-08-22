package com.booleanuk.core;

public class BasketItem {

    private int quantity;
    private Item item;

    public BasketItem(int quantity, Item item) {
        this.quantity = quantity;
        this.item = item;
    }

    public Item getItem() {
        return null;
    }

    public String getItemSku() {
        return this.item.getSku();
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }
}
