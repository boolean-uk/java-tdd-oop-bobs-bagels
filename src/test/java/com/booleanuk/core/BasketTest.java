package com.booleanuk.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.lang.Exception;

public class BasketTest {
    
	public Basket b;

	public BasketTest() {
		this.b = new Basket();
	}

	@Test
	public void addBagelTest() throws Exception{
		b.addBagel("BGLO");
		Assertions.assertEquals( "BGLO Onion Bagel", b.toString());
	}

	@Test
	public void addFillingTest() throws Exception{
		b.addFilling("FILB");
		Assertions.assertEquals("FILB Bacon Filling", b.toString());
	}

	@Test
	public void addCoffeeTest() throws Exception{
		b.addCoffee("COFB");
		Assertions.assertEquals("COFB Black Coffee", b.toString());
	}

	@Test
	public void getCostTest(){
		//"BGLP" Bagel plain 0.39
		Assertions.assertEquals(0.39, b.costOf("BGLP"), 0.0001);
	}

	@Test
	public void removeItemTest() throws Exception{
		b.addCoffee("COFB");
		Assertions.assertTrue(b.toString().contains("Black"));
		Assertions.assertTrue(b.removeItem("COFB"));
		Assertions.assertEquals("", b.toString());
		Assertions.assertFalse(b.removeItem("COFB"));
	}

	// @Test
	// public void getTotalCostTest() throws Exception{
	// 	b.addBagel("BGLP"); // 0.39
	// 	b.addCoffee("COFB"); // 0.99
	// 	b.addFilling("FILB"); // 0.12
	// 	Assertions.assertEquals(0.39 + 0.99 + 0.12, b.getTotalCost(), 0.0001);
	// }

	@Test
    void throwsWhenBasketIsFull() throws Exception {
		for (int i = 0; i < b.getMaxSize(); i++){
			b.addBagel("BGLO");
		}
        Exception exception = assertThrows(Exception.class, () -> b.addBagel("BGLO"));
        assertEquals("Exceeds maximum basket size!", exception.getMessage());
    }

	@Test
	public void discountAppliedTest() throws Exception{
		for(int i = 0; i < 16; i++){
			b.addBagel("BGLP");
		}
		Assertions.assertEquals(5.55, b.getTotalCost(), 0.0001);
		for(int i = 0; i < 6; i++){
			if(i < 2)
				b.addBagel("BGLO");
			if(i < 3)
				b.addCoffee("COFB");
			if(i < 4)
				b.removeItem("BGLP");
			b.addBagel("BGLE");
		}
		Assertions.assertEquals(10.43, b.getTotalCost(), 0.0001);
	}


}
