package com.booleanuk.core;

import java.util.List;

public class Bagel extends Item {

    public Bagel(String sku, float price, String name, String variant) {
        super(sku, price, name, variant);
    }

    public void addFilling(Filling filling) {

    }

    public List<Filling> getFillings() {
        return null;
    }
}
