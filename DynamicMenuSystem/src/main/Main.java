package main;

import model.*;
import manager.MenuManager;
import category.Category;

public class Main {
    public static void main(String[] args) {

        try {
            MenuManager manager = new MenuManager();

            Category food = new Category("Food");
            Category drink = new Category("Drink");

            manager.addItem(new FoodItem(1, "Burger", 150, food, true));
            manager.addItem(new BeverageItem(2, "Coke", 50, drink, "Medium"));

            System.out.println("Original Menu:");
            manager.showMenu();

            manager.sortByPrice();
            System.out.println("\nSorted by Price:");
            manager.showMenu();

            manager.sortByName();
            System.out.println("\nSorted by Name:");
            manager.showMenu();

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}