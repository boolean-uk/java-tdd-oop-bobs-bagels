package com.booleanuk.core.item_types;


import com.booleanuk.core.Item;

import java.util.ArrayList;
import java.util.Arrays;
import java.lang.Exception;
import java.util.List;

public class Bagel extends Item{
	private static final String[] bagelSKU = {"BGLO", "BGLP", "BGLE", "BGLS"};
	private List<Filling> filling;

	public Bagel(String sku) throws Exception{
		super(sku);
		boolean contains = Arrays.stream(Bagel.bagelSKU).anyMatch(sku::equals);
		if(!contains){
			throw new Exception("Must be a valid bagel SKU!");
		}
		this.filling = new ArrayList<Filling>();

	}

	public int getSize(){
		return this.filling.size() + 1; //+1 for the bagel
	}

	public void addFilling(Filling filling){
		this.filling.add(filling);
	}

	public void removeFIlling(String sku){
		for(int i = 0; i < this.filling.size(); i++){
			if(this.filling.get(i).getSKU() == sku)
				this.filling.remove(i);
		}
	}
	
}
