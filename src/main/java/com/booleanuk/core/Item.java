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
        this.inventory.put("BGLO", new Object[]{0.49, "Bagel", "Onion"});
        this.inventory.put("BGLP", new Object[]{0.39, "Bagel", "Plain"});
        this.inventory.put("BGLE", new Object[]{0.49, "Bagel", "Everything"});
        this.inventory.put("BGLS", new Object[]{0.49, "Bagel", "Sesame"});
        this.inventory.put("COFB", new Object[]{0.99, "Coffee", "Black"});
        this.inventory.put("COFW", new Object[]{1.19, "Coffee", "White"});
        this.inventory.put("COFC", new Object[]{1.29, "Coffee", "Capuccino"});
        this.inventory.put("COFL", new Object[]{1.29, "Coffee", "Latte"});
        this.inventory.put("FILB", new Object[]{0.12, "Filling", "Bacon"});
        this.inventory.put("FILE", new Object[]{0.12, "Filling", "Egg"});
        this.inventory.put("FILC", new Object[]{0.12, "Filling", "Cheese"});
        this.inventory.put("FILX", new Object[]{0.12, "Filling", "Cream Cheese"});
        this.inventory.put("FILS", new Object[]{0.12, "Filling", "Smoked Salmon"});
        this.inventory.put("FILH", new Object[]{0.12, "Filling", "Ham"});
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
