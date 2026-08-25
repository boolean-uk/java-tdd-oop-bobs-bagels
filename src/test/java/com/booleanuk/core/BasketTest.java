package com.booleanuk.core;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.booleanuk.core.item_types.Bagel;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.Exception;

public class BasketTest {
    
	private Basket b;
	private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
	private Inventory inventory;

	public BasketTest() {
		this.inventory = new Inventory();
        this.inventory.addEntry("BGLO", 0.49f, "Bagel", "Onion", 6, -0.45f);
        this.inventory.addEntry("BGLP", 0.39f, "Bagel", "Plain", 12, -0.69f);
        this.inventory.addEntry("BGLE", 0.49f, "Bagel", "Everything", 6, -0.45f);
        this.inventory.addEntry("BGLS", 0.49f, "Bagel", "Sesame");
        this.inventory.addEntry("COFB", 0.99f, "Coffee", "Black"); // says there should be a bagel + coffee deal but then the example orders does not show it so skipping...
        this.inventory.addEntry("COFW", 1.19f, "Coffee", "White");
        this.inventory.addEntry("COFC", 1.29f, "Coffee", "Capuccino");
        this.inventory.addEntry("COFL", 1.29f, "Coffee", "Latte");
        this.inventory.addEntry("FILB", 0.12f, "Filling", "Bacon");
        this.inventory.addEntry("FILE", 0.12f, "Filling", "Egg");
        this.inventory.addEntry("FILC", 0.12f, "Filling", "Cheese");
        this.inventory.addEntry("FILX", 0.12f, "Filling", "Cream Cheese");
        this.inventory.addEntry("FILS", 0.12f, "Filling", "Smoked Salmon");
        this.inventory.addEntry("FILH", 0.12f, "Filling", "Ham");
		this.b = new Basket(inventory);
	}

	@Test
	public void addBagelTest() throws Exception{
		Bagel bag = new Bagel("BGLO", inventory);
		b.addBagel(bag);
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

	@Test
	public void getTotalCostTest() throws Exception{
		Bagel bag = new Bagel("BGLP", inventory);
		b.addBagel(bag); // 0.39
		b.addCoffee("COFB"); // 0.99
		bag.addFilling("FILB"); // 0.12
		Assertions.assertEquals(0.39 + 0.99 + 0.12, b.getTotalCost(), 0.0001);
	}

	@Test
	void throwsWhenBasketIsFull() throws Exception {
		Bagel bag = new Bagel("BGLO", inventory);

		for (int i = 0; i < b.getBasketSize(); i++){
			b.addBagel(bag);
		}
		Exception exception = assertThrows(Exception.class, () -> b.addBagel(bag));
		assertEquals("Exceeds maximum basket size!", exception.getMessage());
	}

	@Test
	void throwsWhenBasketIsFull_GigaBagel() throws Exception{
		Bagel bag = new Bagel("BGLO", inventory);
		for (int i = 0; i < b.getBasketSize(); i++){
			bag.addFilling("FILB");
		}
		Exception exception = assertThrows(Exception.class, () -> b.addBagel(bag));
		assertEquals("Exceeds maximum basket size!", exception.getMessage());
	}

	@Test
	public void discountAppliedTest() throws Exception{
		Bagel bagO = new Bagel("BGLO", inventory);
		Bagel bagP = new Bagel("BGLP", inventory);
		Bagel bagE = new Bagel("BGLE", inventory);


		for(int i = 0; i < 16; i++){
			b.addBagel(bagP);
		}
		Assertions.assertEquals(5.55, b.getTotalCost(), 0.0001);
		for(int i = 0; i < 6; i++){
			if(i < 2)
				b.addBagel(bagO);
			if(i < 3)
				b.addCoffee("COFB");
			if(i < 4)
				b.removeItem("BGLP");
			b.addBagel(bagE);
		}
		Assertions.assertEquals(10.43, b.getTotalCost(), 0.0001);
	}

	@BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

	@Test
    void printsExpectedReceipt() throws Exception {
		Bagel bagP = new Bagel("BGLP", inventory);
		for(int i = 0; i < 16; i++){
			b.addBagel(bagP);
		}
		b.getTotalCost();
		String printed = outContent.toString();
		Assertions.assertTrue(printed.contains("~~~ Bob's Bagels ~~~"));
		Assertions.assertTrue(printed.contains("----------------------------"));
		Assertions.assertTrue(printed.contains("Plain Bagel"));
		Assertions.assertTrue(printed.contains("16"));
		Assertions.assertTrue(printed.contains("£6.24"));
		Assertions.assertTrue(printed.contains("(-£0.69)"));
		Assertions.assertTrue(printed.contains("Total"));
		Assertions.assertTrue(printed.contains("£5.55"));
		Assertions.assertTrue(printed.contains("You saved a total of £0.69"));
		Assertions.assertTrue(printed.contains("Thank you for buying!"));
	}
}
