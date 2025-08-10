package com.booleanuk.core;

import java.util.ArrayList;
import java.util.List;

public class Inventory {
    private List<Bagel> bagelList;
    private List<Filling> fillingList;

    public Inventory() {
        this.bagelList = new ArrayList<>();
        this.fillingList = new ArrayList<>();
    }

    public List<Bagel> getBagelList() {
        return bagelList;
    }

    public List<Filling> getFillingList() {
        return fillingList;
    }

    public boolean addBagel(Bagel bagel) {
        return false;
    }

    public boolean addFilling(Filling filling) {
        return false;
    }

    public boolean removeBagel(Bagel bagel) {
        return false;
    }

    public boolean removeFilling(Filling filling) {
        return false;
    }
}
