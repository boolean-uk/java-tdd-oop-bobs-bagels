package com.booleanuk.core.item_types;

import com.booleanuk.core.Item;

import java.util.ArrayList;
import java.util.Arrays;
import java.lang.Exception;
import java.util.List;

public class Bagel extends Item{
	private static final String[] bagelSKU = {"BGLO", "BGLP", "BGLE", "BGLS"};
	private List<Filling> filling;
	private float totalPrice;

	public Bagel(String sku) throws Exception{
		super(sku);
		boolean contains = Arrays.stream(Bagel.bagelSKU).anyMatch(sku::equals);
		if(!contains){
			throw new Exception("Must be a valid bagel SKU!");
		}
		this.filling = new ArrayList<Filling>();

	}

	public int getSize(){
		return this.filling.size();
	}

	public void addFilling(String sku) throws Exception{
		Filling filling = new Filling(sku);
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
