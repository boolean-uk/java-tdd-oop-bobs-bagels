package com.booleanuk.core;

import java.util.HashMap;
import java.util.Map;

public class Item {
    protected float price;
    protected String sku;
    protected String varient;
    protected String name;
    protected int discountCondition;
    protected float discount;
    protected Map<String, Object[]> inventory;

    public Item(String sku) {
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
     	try{
            this.sku = sku;
            this.price = (float) this.inventory.get(sku)[0];
            this.varient = (String) this.inventory.get(sku)[1];
            this.name = (String) this.inventory.get(sku)[2];
            if(this.inventory.get(sku)[3] != null){
                this.discountCondition = (int) this.inventory.get(sku)[3];
                this.discount = (float) this.inventory.get(sku)[4];
            }else{
                this.discountCondition = 0;
                this.discount = 0f;
            }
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

    public int getDiscountCondition(){
        return this.discountCondition;
    }

    public float getDiscount(){
        return this.discount;
    }

}
