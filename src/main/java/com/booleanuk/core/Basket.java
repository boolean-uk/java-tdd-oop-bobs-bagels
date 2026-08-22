package com.booleanuk.core;

import java.util.HashMap;
import java.util.Map;

import com.booleanuk.core.item_types.*;

public class Basket {
	protected static int size = 30;
	private int curSize;
	private Item[] arr;

	public Basket(){
		this.arr = new Item[Basket.size];
		this.curSize = 0;

	}

	public void addBagel(String sku) throws Exception{
		if(curSize >= size)
			throw new Exception("Exceeds maximum basket size!");
		this.arr[this.curSize] = new Bagel(sku);
		this.curSize++;
	}

	public void addCoffee(String sku) throws Exception{
		if(curSize >= size)
			throw new Exception("Exceeds maximum basket size!");
		this.arr[this.curSize] = new Coffee(sku);
		this.curSize++;
	}

	public void addFilling(String sku) throws Exception{
		if(curSize >= size)
			throw new Exception("Exceeds maximum basket size!");
		this.arr[this.curSize] = new Filling(sku);
		this.curSize++;
	}

	public boolean removeItem(String sku){
		for (int i = 0; i < this.curSize; i++){

			if(this.arr[i].getSKU() == sku){
				for (int j = i; j < this.curSize; j++){
					if (j+1 >= this.curSize){
						this.arr[j] = null;
						break;
					}
					this.arr[j] = this.arr[j+1];
				}
				this.arr[i] = this.arr[i+1];
				this.curSize--;
				return true;
			}
		}
		return false;
	}

	public float costOf(String sku){
		return new Item(sku).getPrice();
	}

	public int getMaxSize(){
		return Basket.size;
	}

	public float getTotalCost(){
		float sum = 0f;
		Map<String, Integer> skuDiscounts = new HashMap<String, Integer>();

		for (int i = 0; i < this.curSize; i++){
			String sku = this.arr[i].getSKU();
			int discountCondition = this.arr[i].getDiscountCondition();
			boolean containsSKU = skuDiscounts.containsKey(sku);
			System.err.println(discountCondition);

			if(discountCondition != 0 && !containsSKU){
				skuDiscounts.put(sku, 1);
			}
			if(containsSKU){
				skuDiscounts.replace(sku, skuDiscounts.get(sku) + 1);
			}
			if(containsSKU && skuDiscounts.get(sku) >= discountCondition){
				skuDiscounts.replace(sku, 0);
				sum += this.arr[i].getDiscount();
			}
			sum += this.arr[i].getPrice();
		}
		return sum;
	}
	
	@Override
	public String toString(){
		String tmp = "";
		for (int i = 0; i < this.curSize; i++){
			tmp += this.arr[i].getSKU() + " " + this.arr[i].getName() + " " + this.arr[i].getVarient() + "\n";
		}
		return tmp.trim();
	}

}
