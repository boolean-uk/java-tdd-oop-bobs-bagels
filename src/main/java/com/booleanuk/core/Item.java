package com.booleanuk.core;

public class Item {
    private String name;
    private String variant;
    private String sku;

    public Item(String name, String variant, String sku){
        this.name = name;
        this.variant = variant;
        this.sku = sku;
    }

    public String getName() {
        return name;
    }

    public String getVariant(){
        return variant;
    }

    public String getSku(){
        return sku;
    }

    public float getTotalCost(PriceList priceList){
        return priceList.getPrice(sku);
    }
}
