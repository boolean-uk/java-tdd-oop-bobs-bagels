package com.booleanuk.core;

import java.util.List;
import java.util.ArrayList;
    

public class Bagel extends Item{

    private List<Filling> fillings;

    public Bagel(String sku, String name, String variant, double price) {
        super(sku, name, variant, price);
        this.fillings = new ArrayList<>();
    }

    public void addFilling(Filling filling) {
        fillings.add(filling);
    }

    @Override
    public double getPrice() {
        double total = super.getPrice();
        for (Filling filling : fillings) {
            total += filling.getPrice();
        }
        return total;
    }


}
