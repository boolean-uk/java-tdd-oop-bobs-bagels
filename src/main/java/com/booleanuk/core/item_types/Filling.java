package com.booleanuk.core.item_types;

import com.booleanuk.core.Item;

import java.util.Arrays;
import java.lang.Exception;

public class Filling extends Item {
	
	private static final String[] fillingSKU = {"FILB", "FILE", "FILC", "FILX", "FILS", "FILH"};

	public Filling(String sku) throws Exception{
		super(sku);
		boolean contains = Arrays.stream(Filling.fillingSKU).anyMatch(sku::equals);
		if(!contains){
			throw new Exception("Must be a valid filling SKU!");
		}

	}
}
