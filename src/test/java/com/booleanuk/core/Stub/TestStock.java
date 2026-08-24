package com.booleanuk.core.Stub;

import com.booleanuk.core.interfaces.Stock;

public class TestStock implements Stock {
    private final String allowedSku;

    public TestStock(String allowedSku) {
        this.allowedSku = allowedSku;
    }

    @Override
    public boolean hasItem(String sku) {
        if (sku == null) {
            return false;
        }

        return this.allowedSku.equalsIgnoreCase(sku);
    }
}
