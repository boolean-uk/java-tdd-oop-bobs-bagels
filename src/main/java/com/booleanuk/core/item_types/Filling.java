package com.booleanuk.core.item_types;

import com.booleanuk.core.Stock;
import com.booleanuk.core.Item;

import java.lang.Exception;

public class Filling extends Item {
	

	public Filling(String sku, Stock stock) throws Exception{
		super(sku, stock);
		boolean contains = stock.hasItem(sku)& sku.contains("FIL");
		if(!contains){
			throw new Exception("Must be a valid filling SKU!");
		}

	}
}
