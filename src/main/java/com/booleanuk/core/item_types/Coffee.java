package com.booleanuk.core.item_types;

import com.booleanuk.core.Item;

import java.util.Arrays;
import java.lang.Exception;

public class Coffee extends Item {
 	private static final String[] coffeeSKU = {"COFB", "COFW", "COFC", "COFL"};

	public Coffee(String sku) throws Exception{
		super(sku);
		boolean contains = Arrays.stream(Coffee.coffeeSKU).anyMatch(sku::equals);
		if(!contains){
			throw new Exception("Must be a valid coffee SKU!");
		}

	}   
}
