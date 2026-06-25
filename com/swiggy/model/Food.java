package com.swiggy.model;

public class Food {
    private int id;
    private String name;
    private String category;
    private double price;
    private boolean isAvailable;

    public Food(int id, String name, String category, double price) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.isAvailable = true;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return isAvailable; }

    // Setters
    public void setAvailable(boolean available) { isAvailable = available; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return String.format("[%d] %-25s | %-15s | Rs. %.2f | %s",
                id, name, category, price, isAvailable ? "Available" : "Not Available");
    }
}
