package com.booleanuk.core;

import java.util.HashMap;
import java.util.Map;

public class Item {
    protected float price;
    protected String sku;
    protected String varient;
    protected String name;
    protected Map<String, Object[]> inventory;

    public Item(String sku) {
        this.inventory = new HashMap<String, Object[]>();
        this.inventory.put("BGLO", new Object[]{0.49f, "Bagel", "Onion"});
        this.inventory.put("BGLP", new Object[]{0.39f, "Bagel", "Plain"});
        this.inventory.put("BGLE", new Object[]{0.49f, "Bagel", "Everything"});
        this.inventory.put("BGLS", new Object[]{0.49f, "Bagel", "Sesame"});
        this.inventory.put("COFB", new Object[]{0.99f, "Coffee", "Black"});
        this.inventory.put("COFW", new Object[]{1.19f, "Coffee", "White"});
        this.inventory.put("COFC", new Object[]{1.29f, "Coffee", "Capuccino"});
        this.inventory.put("COFL", new Object[]{1.29f, "Coffee", "Latte"});
        this.inventory.put("FILB", new Object[]{0.12f, "Filling", "Bacon"});
        this.inventory.put("FILE", new Object[]{0.12f, "Filling", "Egg"});
        this.inventory.put("FILC", new Object[]{0.12f, "Filling", "Cheese"});
        this.inventory.put("FILX", new Object[]{0.12f, "Filling", "Cream Cheese"});
        this.inventory.put("FILS", new Object[]{0.12f, "Filling", "Smoked Salmon"});
        this.inventory.put("FILH", new Object[]{0.12f, "Filling", "Ham"});
     	try{
            this.sku = sku;
            this.price = (float) this.inventory.get(sku)[0];
            this.varient = (String) this.inventory.get(sku)[1];
            this.name = (String) this.inventory.get(sku)[2];
		}
		catch (Exception e){
			System.out.println("Not a valid SKU");
			throw e;
		}

    }

    public float getPrice(){
        return this.price;
    }

    public String getSKU(){
        return this.sku;
    }

    public String getVarient(){
        return this.varient;
    }

    public String getName(){
        return this.name;
    }


}
