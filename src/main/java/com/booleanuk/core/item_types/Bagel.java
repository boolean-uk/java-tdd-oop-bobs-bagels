package com.booleanuk.core.item_types;

import com.booleanuk.core.Stock;
import com.booleanuk.core.Item;

import java.util.ArrayList;
import java.lang.Exception;
import java.util.List;

public class Bagel extends Item{
	private List<Filling> filling;
	private float totalPrice;

	public Bagel(String sku, Stock stock) throws Exception{
		super(sku, stock);
		boolean contains = stock.hasItem(sku) & sku.contains("BGL");
		if(!contains){
			throw new Exception("Must be a valid bagel SKU!");
		}
		this.filling = new ArrayList<Filling>();

	}

	public int getSize(){
		return this.filling.size();
	}

	public void addFilling(String sku) throws Exception{
		Filling filling = new Filling(sku, this.getStock());
		this.filling.add(filling);
		this.totalPrice += filling.getPrice();
	}

	public void removeFIlling(String sku){
		for(int i = 0; i < this.filling.size(); i++){
			if(this.filling.get(i).getSKU() == sku)
				this.filling.remove(i);
		}
	}

	@Override
	public float getPrice(){
		return this.price + this.totalPrice;
	}
	
}
