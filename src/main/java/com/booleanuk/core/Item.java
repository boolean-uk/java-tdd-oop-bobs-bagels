package com.booleanuk.core;

public class Item {
    protected float price;
    protected String sku;
    protected String varient;
    protected String name;
    protected int discountCondition;
    protected float discount;
    protected Stock stock;

    public Item(String sku, Stock stock) {
        this.stock = stock;
     	try{
            this.sku = sku;
            this.price = this.stock.getPrice(sku);
            this.varient = this.stock.getVarient(sku);
            this.name = this.stock.getName(sku);
            this.discountCondition = this.stock.getDiscountCondition(sku);
            this.discount = this.stock.getDiscount(sku);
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
