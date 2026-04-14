package model;

import category.Category;

public class FoodItem extends MenuItem {
    private boolean isVeg;

    public FoodItem(int id, String name, double price, Category category, boolean isVeg) {
        super(id, name, price, category);
        this.isVeg = isVeg;
    }

    public void display() {
        System.out.println("Food: " + getName() + " - " + getPrice() +
                (isVeg ? " (Veg)" : " (Non-Veg)"));
    }
}