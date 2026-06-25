package com.swiggy.model;

import java.util.List;

public class Restaurant {
    private int id;
    private String name;
    private String cuisine;
    private String location;
    private double rating;
    private List<Food> menu;

    public Restaurant(int id, String name, String cuisine, String location, double rating, List<Food> menu) {
        this.id = id;
        this.name = name;
        this.cuisine = cuisine;
        this.location = location;
        this.rating = rating;
        this.menu = menu;
    }

    // Getters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCuisine() { return cuisine; }
    public String getLocation() { return location; }
    public double getRating() { return rating; }
    public List<Food> getMenu() { return menu; }

    @Override
    public String toString() {
        return String.format("[%d] %-20s | %-15s | %-15s | Rating: %.1f",
                id, name, cuisine, location, rating);
    }
}
