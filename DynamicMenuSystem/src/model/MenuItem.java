package model;

import category.Category;

public abstract class MenuItem implements Comparable<MenuItem> {
    private int id;
    private String name;
    private double price;
    private Category category;

    public MenuItem(int id, String name, double price, Category category) {
        if (price <= 0) {
            throw new IllegalArgumentException("Invalid price!");
        }
        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    public double getPrice() { return price; }
    public String getName() { return name; }
    // public int getid()
    // {
    //     return id;
    // }
    // public Category getCategory()
    // {
    //     return category;
    // }
    public abstract void display();

    @Override
    public int compareTo(MenuItem o) {
        return Double.compare(this.price, o.price);
    }
}