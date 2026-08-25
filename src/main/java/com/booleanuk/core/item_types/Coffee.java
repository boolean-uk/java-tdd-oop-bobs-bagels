package com.booleanuk.core.item_types;

import com.booleanuk.core.Stock;
import com.booleanuk.core.Item;

import java.lang.Exception;

public class Coffee extends Item {

	public Coffee(String sku, Stock stock) throws Exception{
		super(sku, stock);
		boolean contains = stock.hasItem(sku) & sku.contains("COF");
		if(!contains){
			throw new Exception("Must be a valid coffee SKU!");
		}

	}   
}
