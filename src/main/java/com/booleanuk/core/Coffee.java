package com.booleanuk.core;

public class Coffee implements Item{
    private String name;
    private String variant;
    private String sku;

    public Coffee(String name){
        this.name = name;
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
}
