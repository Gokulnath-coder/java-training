package com.swiggy.service;

import com.swiggy.model.Food;
import com.swiggy.model.Restaurant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MenuService {

    private List<Restaurant> restaurants;

    public MenuService() {
        this.restaurants = loadRestaurants();
    }

    private List<Restaurant> loadRestaurants() {
        List<Restaurant> list = new ArrayList<>();

        // Restaurant 1 - Biryani House
        List<Food> biryaniMenu = Arrays.asList(
                new Food(1, "Chicken Biryani",    "Biryani",  180.00),
                new Food(2, "Mutton Biryani",     "Biryani",  250.00),
                new Food(3, "Veg Biryani",        "Biryani",  130.00),
                new Food(4, "Raita",              "Side",      30.00),
                new Food(5, "Gulab Jamun",        "Dessert",   50.00)
        );
        list.add(new Restaurant(1, "Biryani House", "Biryani", "Anna Nagar", 4.5, biryaniMenu));

        // Restaurant 2 - Pizza Palace
        List<Food> pizzaMenu = Arrays.asList(
                new Food(6,  "Margherita Pizza",  "Pizza",    199.00),
                new Food(7,  "Pepperoni Pizza",   "Pizza",    299.00),
                new Food(8,  "BBQ Chicken Pizza", "Pizza",    349.00),
                new Food(9,  "Garlic Bread",      "Starter",   89.00),
                new Food(10, "Pasta Arrabbiata",  "Pasta",    179.00)
        );
        list.add(new Restaurant(2, "Pizza Palace", "Italian", "RS Puram", 4.2, pizzaMenu));

        // Restaurant 3 - Dosa Corner
        List<Food> dosaMenu = Arrays.asList(
                new Food(11, "Masala Dosa",       "Dosa",      60.00),
                new Food(12, "Ghee Roast Dosa",   "Dosa",      80.00),
                new Food(13, "Idli (2 pcs)",      "Breakfast", 40.00),
                new Food(14, "Vada (2 pcs)",      "Breakfast", 45.00),
                new Food(15, "Filter Coffee",     "Drinks",    30.00)
        );
        list.add(new Restaurant(3, "Dosa Corner", "South Indian", "RS Puram", 4.7, dosaMenu));

        return list;
    }

    public List<Restaurant> getAllRestaurants() {
        return restaurants;
    }

    public Restaurant getRestaurantById(int id) {
        return restaurants.stream()
                .filter(r -> r.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void displayAllRestaurants() {
        System.out.println("\n========== AVAILABLE RESTAURANTS ==========");
        System.out.printf("%-5s %-20s %-15s %-15s %s%n", "ID", "Name", "Cuisine", "Location", "Rating");
        System.out.println("--------------------------------------------");
        restaurants.forEach(System.out::println);
        System.out.println("============================================\n");
    }

    public void displayMenu(Restaurant restaurant) {
        System.out.println("\n========== MENU: " + restaurant.getName() + " ==========");
        System.out.printf("%-5s %-25s %-15s %s%n", "ID", "Item", "Category", "Price");
        System.out.println("--------------------------------------------------");
        restaurant.getMenu().forEach(System.out::println);
        System.out.println("==================================================\n");
    }

    public Food getFoodById(Restaurant restaurant, int foodId) {
        return restaurant.getMenu().stream()
                .filter(f -> f.getId() == foodId && f.isAvailable())
                .findFirst()
                .orElse(null);
    }
}
