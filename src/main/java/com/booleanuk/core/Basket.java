package com.booleanuk.core;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import com.booleanuk.core.item_types.*;

public class Basket {
	private static int size = 30;
	private int curSize;
	private Item[] arr;
	private final Stock stock; // Should be static?

	public Basket(Stock stock){
		this.arr = new Item[Basket.size];
		this.curSize = 0;
		this.stock = stock;

	}

	public void addBagel(Bagel bag) throws Exception{ // only one using acuall bagel, only because bagel has its own "basket" of fillings
		if(curSize + bag.getSize() >= getBasketSize()) // could do String... n
			throw new Exception("Exceeds maximum basket size!");
		this.arr[this.curSize] = bag;
		this.curSize += bag.getSize() + 1; // + 1 for bagel
	}

	public void addCoffee(String sku) throws Exception{
		if(curSize >= getBasketSize())
			throw new Exception("Exceeds maximum basket size!");
		if(!this.stock.hasItem(sku)){
			throw new Exception("Not a valid SKU");
		}
		this.arr[this.curSize] = new Coffee(sku, this.stock);
		this.curSize++;
	}

	public void addFilling(String sku) throws Exception{
		if(curSize >= getBasketSize())
			throw new Exception("Exceeds maximum basket size!");
		if(!this.stock.hasItem(sku)){
			throw new Exception("Not a valid SKU");
		}
		this.arr[this.curSize] = new Filling(sku, this.stock);
		this.curSize++;
	}

	public boolean removeItem(String sku){
		for (int i = 0; i < this.curSize; i++){
			if(!(this.arr[i].getSKU() == sku)){
				continue;
			}
			for (int j = i; j < this.curSize; j++){
				if (j+1 >= this.curSize){
					this.arr[j] = null;
					break;
				}
				this.arr[j] = this.arr[j+1];
			}
			this.arr[i] = this.arr[i+1];
			this.curSize--;
			return true;

		}
		return false;
	}

	public float costOf(String sku){
		return stock.getPrice(sku);
	}

	public int getBasketSize(){
		return Basket.size;
	}

	protected static void setBasketSize(int size){
		Basket.size = size;
	}

	private record Pair(int count, float discount){}

	private String padding(int max, String str){
		return " ".repeat((max/2) - (str.length()/2)) + str;
	}

	private String paddTwo(int max, String str1, String str2){
		int padd = max- str1.length() - str2.length();
		return str1 +" ".repeat(padd) + str2;
	}

	private String buildPrint(Map<String,Pair> skuDiscounts, float sum){
		String print ="";
		String bobString = "~~~ Bob's Bagels ~~~";
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
		String dateTime = LocalDateTime.now().format(formatter);
		int maxStringSize = 28;	
		String div = "-".repeat(maxStringSize) + "\n";
		
		print += padding(maxStringSize, bobString) + "\n" + padding(maxStringSize, dateTime) + "\n" + div;
		String tmp = "";
		float totDisc = 0f;
		for (Map.Entry<String, Pair> entry : skuDiscounts.entrySet()) {
			String sku = entry.getKey();
			Pair pair = entry.getValue();
			String nameVarient = this.stock.getName(sku) + " " + this.stock.getVarient(sku);
			String price =  "£" + String.format("%.2f", this.stock.getPrice(sku)*pair.count);
			String amountPrice = paddTwo(10, ""+ pair.count, price);
			tmp += paddTwo(maxStringSize, nameVarient, amountPrice)+ "\n";
			if(pair.discount != 0){
				tmp += paddTwo(maxStringSize, "", "(-£" + Math.abs(pair.discount) + ")") + "\n";
				totDisc += pair.discount;
			}

		}
		print += tmp;
		print += div + paddTwo(maxStringSize, "Total", "£"+ String.format("%.2f", sum))+ "\n";
		print += "\n" + padding(maxStringSize, "You saved a total of " + "£"+ String.format("%.2f", Math.abs(totDisc))) + "\n";
		print += "\n" + padding(maxStringSize, "Thank you for buying!");
		return print;
	}

	public float getTotalCost(){	
		float sum = 0f;
		Map<String, Pair> skuDiscounts = new HashMap<String, Pair>();

		for (int i = 0; i < this.curSize; i++){
			String sku = this.arr[i].getSKU();
			int discountCondition = this.arr[i].getDiscountCondition();
			boolean containsSKU = skuDiscounts.containsKey(sku);
			// System.err.println(discountCondition);

			if(!containsSKU){
				skuDiscounts.put(sku, new Pair(1, 0f));
			}else{
				skuDiscounts.computeIfPresent(sku, (s, p) -> new Pair(p.count() + 1, p.discount()));
				// System.err.println(skuDiscounts.get(sku).count);
			}
			if(containsSKU && discountCondition != 0 && skuDiscounts.get(sku).count % discountCondition == 0){
				float discount = this.arr[i].getDiscount();
				skuDiscounts.computeIfPresent(sku, (s, p) -> new Pair(p.count(), p.discount() + discount));
				sum += discount;
			}
			sum += this.arr[i].getPrice();
		}

		System.out.println(this.buildPrint(skuDiscounts, sum));
		// System.err.println(this.buildPrint(skuDiscounts, sum));
		return sum;
	}
	
	@Override
	public String toString(){
		String tmp = "";
		for (int i = 0; i < this.curSize; i++){
			tmp += this.arr[i].getSKU() + " " + this.arr[i].getName() + " " + this.arr[i].getVarient() + "\n";
		}
		return tmp.trim();
	}

}
