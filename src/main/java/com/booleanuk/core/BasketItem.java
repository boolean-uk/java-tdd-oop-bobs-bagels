package com.booleanuk.core;

public class BasketItem {
    private Bagel bagel;
    private Filling filling;
    private int quantity;

    public BasketItem(Bagel bagel, int quantity) {
        this.bagel = bagel;
        this.quantity = quantity;
    }

    public Bagel getBagel() {
        return bagel;
    }

    public boolean setBagel(Bagel bagel) {
        this.bagel = bagel;
        return false;
    }

    public Filling getFilling() {
        return filling;
    }

    public boolean setFilling(Filling filling) {
        this.filling = filling;
        return true;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean setQuantity(int quantity) {
        this.quantity = quantity;
        return false;
    }

    public float getTotalCost() {
        if(filling!=null){
            return (bagel.getPrice()+filling.getPrice())*quantity;
        }
        return bagel.getPrice()*quantity;
    }
}
