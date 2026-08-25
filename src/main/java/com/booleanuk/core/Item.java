package com.booleanuk.core;

public class Item {
    protected float price;
    private String sku;
    private String varient;
    private String name;
    private int discountCondition;
    private float discount;
    private Stock stock;

    public Item(String sku, Stock stock) {
        setStock(stock);
     	try{
            setSKU(sku);
            setPrice(this.stock.getPrice(sku));
            setVarient(this.stock.getVarient(sku));
            setName(this.stock.getName(sku));
            setDiscountCondition(this.stock.getDiscountCondition(sku));
            setDiscount(this.stock.getDiscount(sku));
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

    protected Stock getStock(){
        return this.stock;
    }
    
    private void setPrice(float price){
        this.price = price;
    }

    private void setSKU(String sku){
        this.sku = sku;
    }

    private void setVarient(String varient){
        this.varient = varient;
    }

    private void setName(String name){
        this.name = name;
    }

    private void setDiscountCondition(int discountCondition){
        this.discountCondition = discountCondition;
    }

    private void setDiscount(float discount){
        this.discount = discount;
    }

    private void setStock(Stock stock){
        this.stock = stock;
    }

}
