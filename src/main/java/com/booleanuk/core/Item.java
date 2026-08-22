package com.booleanuk.core;

public class Item {
    protected float price;
    protected String sku;
    protected String varient;
    protected String name;
    protected int discountCondition;
    protected float discount;
    protected Inventory inventory;

    public Item(String sku) {
        this.inventory = new Inventory();
     	try{
            this.sku = sku;
            this.price = this.inventory.getPrice(sku);
            this.varient = this.inventory.getVarient(sku);
            this.name = this.inventory.getName(sku);
            this.discountCondition = this.inventory.getDiscountCondition(sku);
            this.discount = this.inventory.getDiscount(sku);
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
