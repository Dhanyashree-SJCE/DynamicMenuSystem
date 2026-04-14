package model;

import category.Category;

public class BeverageItem extends MenuItem {
    private String size;

    public BeverageItem(int id, String name, double price, Category category, String size) {
        super(id, name, price, category);
        this.size = size;
    }

    public void display() {
        System.out.println("Drink: " + getName() + " - " + getPrice() + " Size: " + size);
    }
}