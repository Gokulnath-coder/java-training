package com.swiggy.service;

import com.swiggy.model.Food;
import com.swiggy.model.Restaurant;
import java.util.LinkedHashMap;
import java.util.Map;

public class BookingService {

    private Map<Food, Integer> cart;      // Food -> Quantity
    private Restaurant selectedRestaurant;

    public BookingService() {
        this.cart = new LinkedHashMap<>();
    }

    public void setRestaurant(Restaurant restaurant) {
        this.selectedRestaurant = restaurant;
        this.cart.clear();  // Clear cart when switching restaurant
        System.out.println("✔ Restaurant selected: " + restaurant.getName());
    }

    public Restaurant getSelectedRestaurant() {
        return selectedRestaurant;
    }

    public boolean addToCart(Food food, int quantity) {
        if (food == null || quantity <= 0) {
            System.out.println("✘ Invalid item or quantity.");
            return false;
        }
        cart.merge(food, quantity, Integer::sum);
        System.out.println("✔ Added to cart: " + food.getName() + " x" + quantity);
        return true;
    }

    public boolean removeFromCart(Food food) {
        if (!cart.containsKey(food)) {
            System.out.println("✘ Item not found in cart.");
            return false;
        }
        cart.remove(food);
        System.out.println("✔ Removed from cart: " + food.getName());
        return true;
    }

    public void displayCart() {
        if (cart.isEmpty()) {
            System.out.println("\n  Your cart is empty!\n");
            return;
        }
        System.out.println("\n================ YOUR CART ================");
        System.out.printf("  Restaurant: %s%n%n", selectedRestaurant.getName());
        System.out.printf("  %-22s %5s  %10s%n", "Item", "Qty", "Amount");
        System.out.println("  ------------------------------------------");
        cart.forEach((food, qty) ->
                System.out.printf("  %-22s x%-4d  Rs. %6.2f%n", food.getName(), qty, food.getPrice() * qty));
        System.out.println("  ------------------------------------------");
        System.out.printf("  %-28s  Rs. %6.2f%n", "TOTAL", getCartTotal());
        System.out.println("===========================================\n");
    }

    public double getCartTotal() {
        return cart.entrySet().stream()
                .mapToDouble(e -> e.getKey().getPrice() * e.getValue())
                .sum();
    }

    public Map<Food, Integer> getCart() {
        return cart;
    }

    public boolean isCartEmpty() {
        return cart.isEmpty();
    }

    public void clearCart() {
        cart.clear();
        System.out.println("✔ Cart cleared.");
    }
}
