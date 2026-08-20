package com.booleanuk.core;

public class Basket {
	private int size;
	private Object[] arr;

	public Basket(){
		this.size = 10;
		this.arr = new Object[this.size];
	}

	public void addBagel(String sku){

	}

	public void addCoffee(String sku){

	}

	public void addFilling(String sku){

	}

	public boolean removeBagel(String sku){
		return false;
	}

	public boolean removeCoffee(String sku){
		return false;
	}

	public boolean removeFilling(String sku){
		return false;
	}

	public float totalCost(){
		return 0f;
	}

	protected void changeSize(){

	}
	
	@Override
	public String toString(){
		String tmp = "";
		return tmp;
	}

}
