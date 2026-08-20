package com.booleanuk.core;

import org.junit.jupiter.api.Assertions;

import com.booleanuk.core.item_types.Bagel;
import com.booleanuk.core.item_types.Coffee;


public class BasketTest {
    
	public Basket b;

	public BasketTest() {
		this.b = new Basket();
	}

	@Test
	public void addBagelTest(){
		b.addBagel("BGLO");
		Assertions.assertEquals( "BGLO Onion Bagel", b.toString());
	}

	@Test
	public void addFillingTest(){
		b.addFilling("FILB");
		Assertions.assertEquals("FILB Bacon Filling", b.toString());
	}

	@Test
	public void addCoffeeTest(){
		b.addCoffee("COFB");
		Assertions.assertEquals("COFB Black Coffee", b.toString());
	}

	@Test
	public void getCostTest(){
		//"BGLP" Bagel plain 0.39
		Assertions.assertEquals(0.39, b.costOf("BGLP"));
	}

}
