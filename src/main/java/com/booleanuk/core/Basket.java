package com.booleanuk.core;

import com.booleanuk.core.item_types.*;

public class Basket {
	protected static int size = 10;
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
				this.arr[i] = null;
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
		for (int i = 0; i < this.curSize; i++){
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
