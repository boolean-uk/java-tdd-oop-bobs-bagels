package com.booleanuk.core;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private Map<String, Object[]> inventory;

    public Inventory(){
        this.inventory = new HashMap<String, Object[]>();
        this.inventory.put("BGLO", new Object[]{0.49f, "Bagel", "Onion", 6, -0.45f});
        this.inventory.put("BGLP", new Object[]{0.39f, "Bagel", "Plain", 12, -0.69f});
        this.inventory.put("BGLE", new Object[]{0.49f, "Bagel", "Everything", 6, -0.45f});
        this.inventory.put("BGLS", new Object[]{0.49f, "Bagel", "Sesame", null});
        this.inventory.put("COFB", new Object[]{0.99f, "Coffee", "Black", null}); // says there should be a bagel + coffee deal but then the example orders does not show it so skipping...
        this.inventory.put("COFW", new Object[]{1.19f, "Coffee", "White", null});
        this.inventory.put("COFC", new Object[]{1.29f, "Coffee", "Capuccino", null});
        this.inventory.put("COFL", new Object[]{1.29f, "Coffee", "Latte", null});
        this.inventory.put("FILB", new Object[]{0.12f, "Filling", "Bacon", null});
        this.inventory.put("FILE", new Object[]{0.12f, "Filling", "Egg", null});
        this.inventory.put("FILC", new Object[]{0.12f, "Filling", "Cheese", null});
        this.inventory.put("FILX", new Object[]{0.12f, "Filling", "Cream Cheese", null});
        this.inventory.put("FILS", new Object[]{0.12f, "Filling", "Smoked Salmon", null});
        this.inventory.put("FILH", new Object[]{0.12f, "Filling", "Ham", null});
    }

    public float getPrice(String sku){
        return (float) this.inventory.get(sku)[0];
    }

    public String getVarient(String sku){
        return (String) this.inventory.get(sku)[1];
    }

    public String getName(String sku){
        return (String) this.inventory.get(sku)[2];
    }

    public int getDiscountCondition(String sku){
        Object dsc = this.inventory.get(sku)[3];
        if(dsc != null){
            return (int) dsc;
        }else{
            return 0;
        }
    }

    public float getDiscount(String sku){
        Object dsc = this.inventory.get(sku)[3];
        if(dsc != null){
            return (float) this.inventory.get(sku)[4];
        }else{
            return 0f;
        }
    }
}
