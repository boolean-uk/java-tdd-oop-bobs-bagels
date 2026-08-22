package com.booleanuk.core;

public abstract class Item {
    private String sku;
    private String name;
    private String variant;
    private double price;

    public Item(String sku, String name, String variant, double price) {
        this.sku = sku;
        this.name = name;
        this.variant = variant;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String getSku() {
        return sku;
    }

    public String getVariant() {
        return variant;
    }

    public String getName() {
        return name;
    }

}
