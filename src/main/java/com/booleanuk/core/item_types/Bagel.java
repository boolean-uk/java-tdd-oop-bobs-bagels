package com.booleanuk.core.item_types;


import com.booleanuk.core.Item;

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

	}

	public void addFilling(Filling filling){
		this.filling.add(filling);
	} // remove this? is does this even work?
	
}
