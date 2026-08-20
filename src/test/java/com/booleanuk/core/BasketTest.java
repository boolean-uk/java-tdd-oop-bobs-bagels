package com.booleanuk.core;

public class BasketTest {
    
	public Basket b;

	public BasketTest() {
		this.b = new Basket();
	}

	@Test
	public void addBagelTest(){
		Bagel bag = new Bagel("BGLO");
		b.addBagel(bag);
		Assertions.assertEquals( "BGLO Onion Bagel", b.toString());
	}

	@Test
	public void addToppingTest(){
		Topping top = new Topping("FILB");
		b.addTopping(top);
		Assertions.assertEquals("FILB Bacon Filling", b.toString());
	}

	@Test
	public void addCoffeeTest(){
		Coffee top = new Coffee("COFB");
		b.addCoffee(top);
		Assertions.assertEquals("COFB Black Coffee", b.toString());
	}

	@Test
	public void getCostTest(){
		Bagel bag = new Bagel("BGLP"); // Bagel plain 0.39
		bag.addTopping("FILS"); // Smoked Salmon 0.12
		b.addBagel(bag);
		Assertions.assertEquals(0.39 + 0.12, b.getCost(bag));
	}

}
