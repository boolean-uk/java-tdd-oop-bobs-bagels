package com.booleanuk.core;

import java.util.ArrayList;
import java.util.List;

public class Bagel extends Item {
    private List<Filling> fillings;

    public Bagel(String sku, float price, String name, String variant) {
        super(sku, price, name, variant);
        this.fillings = new ArrayList<>();
    }

    public void addFilling(Filling filling) {
        this.fillings.add(filling);
    }

    public List<Filling> getFillings() {
        return this.fillings;
    }
}
