package com.booleanuk.core;

public class Bagel implements Item{
    private String name;
    private String variant;
    private String sku;
    private Filling filling;

    public Bagel(String variant, String sku){
        name = "Bagel";
        this.variant = variant;
        this.sku = sku;
    }

    public String getName() {
        return name;
    }

    public String getVariant(){
        return variant;
    }

    public String getCombiSku(){
        if (filling != null){
            return sku + "-" + filling.getSku();
        }
        return sku;
    }

    public String getSku(){
        return sku;
    }

    public boolean setFilling(Filling filling){
        this.filling = filling;
        return true;
    }

    public float getPrice(){

    }
}
