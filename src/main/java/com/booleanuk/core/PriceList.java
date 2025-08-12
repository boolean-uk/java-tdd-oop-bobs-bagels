package com.booleanuk.core;

import java.util.HashMap;
import java.util.Map;

public class PriceList {
    private Map<String, Float> priceList;

    public PriceList(){
        priceList = new HashMap<String, Float>();
    }

    public float getPrice(String sku){
        return priceList.get(sku);
    }

    public void setPrice(String sku, float price){
        priceList.put(sku, price);
    }
}
