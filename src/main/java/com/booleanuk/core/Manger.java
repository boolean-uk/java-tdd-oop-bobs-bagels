package com.booleanuk.core;

public class Manger extends Basket{
    
    public Manger(Inventory inventory) {
        super(inventory);
        //TODO Auto-generated constructor stub
    }

    public static void changeBasketSize(int size){
        Basket.setBasketSize(size);
    }

   //public  
}
