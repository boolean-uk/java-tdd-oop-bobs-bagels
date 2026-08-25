package com.booleanuk.core;

public interface Stock {
    boolean hasItem(String sku);
    public float getPrice(String sku);
    public String getVarient(String sku);
    public String getName(String sku);
    public int getDiscountCondition(String sku);
    public float getDiscount(String sku);
}
