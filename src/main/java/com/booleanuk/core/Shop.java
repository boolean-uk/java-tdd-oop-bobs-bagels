package com.booleanuk.core;

import java.util.Map;
import java.util.HashMap;

public class Shop {
	private Map<String, Integer> stock;

	public Shop(){
                this.stock = new HashMap<String, Integer>();
                this.stock.put("BGLO", 20);
                this.stock.put("BGLP", 21);
                this.stock.put("BGLE", 22);
                this.stock.put("BGLS", 23);
                this.stock.put("COFB", 24);
                this.stock.put("COFW", 25);
                this.stock.put("COFC", 26);
                this.stock.put("COFL", 27);
                this.stock.put("FILB", 28);
                this.stock.put("FILE", 29);
                this.stock.put("FILC", 30);
                this.stock.put("FILX", 31);
                this.stock.put("FILS", 32);
                this.stock.put("FILH", 33);
	}
}

