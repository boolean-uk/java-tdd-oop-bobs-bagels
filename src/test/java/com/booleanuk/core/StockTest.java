package com.booleanuk.core;

import com.booleanuk.core.Stub.TestStock;
import com.booleanuk.core.interfaces.Stock;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class StockTest  {

    @Test
    public void basketAcceptsItemWithTestStock() throws Exception {
        Stock testStock = new TestStock("BGLO");
        Basket basket = new Basket(testStock);

        Item item1 = new Bagel("BGLO", 0.12f, "Bagel", "Ham");

        basket.addItemToBasket(item1);

        Assertions.assertEquals(1, basket.getTotalItemsCount());
    }

    @Test
    public void basketItemIsRejectedWhenAddedToRealInventoryWithNoSku() {
        Stock inventory = new Inventory();
        Basket basket = new Basket(inventory);

        Item item1 = new Bagel("BGLO", 0.12f, "Bagel", "Ham");

        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            basket.addItemToBasket(item1);
        });
    }
}
