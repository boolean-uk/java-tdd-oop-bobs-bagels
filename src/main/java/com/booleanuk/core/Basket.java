package com.booleanuk.core;

import com.booleanuk.core.interfaces.Stock;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

public class Basket {
    private List<BasketItem> basketItems;
    private int maximumCapacity;
    private Stock stock;

    public Basket(Stock stock) {
        this.basketItems = new ArrayList<>();
        this.maximumCapacity = 5;
        this.stock = stock;
    }

    public int getTotalItemsCount() {
        int itemQuantities = this.basketItems
                .stream()
                .mapToInt(BasketItem::getQuantity)
                .sum();

        return itemQuantities;
    }

    public List<BasketItem> getAllItems() {
        return this.basketItems;
    }

    public void addItemToBasket(Item item) throws Exception {

        if (getTotalItemsCount() >= maximumCapacity) {
            throw new IllegalStateException("Basket is full, you can not add more items.");
        }

        if(!this.stock.hasItem(item.getSku())) {
            throw new IllegalArgumentException("Item does not exist in inventory");
        }

        Optional<BasketItem> existingBasketItem = basketItems.stream()
                .filter(bi -> bi.getItemSku().equals(item.getSku()))
                .findFirst();

        if (existingBasketItem.isPresent()) {
            int existingQuantity = existingBasketItem.get().getQuantity();
            existingBasketItem.get().setQuantity(existingQuantity + 1);
        } else {
            basketItems.add(new BasketItem(1, item));
        }
    }

    public void removeBasketItemBySku(String sku) {
        Optional<BasketItem> existingBasketItem = basketItems.stream()
                .filter(bi -> bi.getItemSku().equals(sku))
                .findFirst();

        if (existingBasketItem.isPresent()) {
            this.basketItems = this.basketItems
                    .stream()
                    .filter(bi -> !bi.getItemSku().equals(sku))
                    .toList();
        } else {
            throw new NoSuchElementException("Basket item with sku " + sku + " not found.");
        }
    }

    public void updateMaximumBasketCapacity(int size) {
        this.maximumCapacity = size;
    }

    public int getMaximumCapacity() {
        return this.maximumCapacity;
    }
}
