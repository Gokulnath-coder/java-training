package com.swiggy.ui;

import com.swiggy.model.Food;
import com.swiggy.model.Restaurant;
import com.swiggy.service.BookingService;
import com.swiggy.service.MenuService;
import com.swiggy.service.PaymentService;
import java.util.Scanner;

public class SwiggyApp {

    private static MenuService menuService = new MenuService();
    private static BookingService bookingService = new BookingService();
    private static PaymentService paymentService = new PaymentService();
    private static Scanner scanner = new Scanner(System.in);
    private static String customerName = "";

    public static void main(String[] args) {
        printBanner();
        System.out.print("Enter your name: ");
        customerName = scanner.nextLine().trim();
        System.out.println("\nWelcome, " + customerName + "! 🍔");

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = getIntInput("Enter choice: ");
            switch (choice) {
                case 1: browseRestaurants(); break;
                case 2: viewCart();          break;
                case 3: checkout();          break;
                case 4: viewOrderHistory();  break;
                case 5:
                    System.out.println("\nThank you for using Swiggy! Goodbye 👋\n");
                    running = false;
                    break;
                default:
                    System.out.println("✘ Invalid option. Please try again.");
            }
        }
        scanner.close();
    }

    // ──────────────── BROWSE RESTAURANTS ────────────────
    private static void browseRestaurants() {
        menuService.displayAllRestaurants();
        int restId = getIntInput("Select Restaurant ID (0 to go back): ");
        if (restId == 0) return;

        Restaurant restaurant = menuService.getRestaurantById(restId);
        if (restaurant == null) {
            System.out.println("✘ Restaurant not found.");
            return;
        }

        if (bookingService.getSelectedRestaurant() != null
                && bookingService.getSelectedRestaurant().getId() != restId
                && !bookingService.isCartEmpty()) {
            System.out.println("⚠ Switching restaurant will clear your current cart. Proceed? (y/n): ");
            if (!scanner.nextLine().trim().equalsIgnoreCase("y")) return;
        }

        bookingService.setRestaurant(restaurant);
        browseMenu(restaurant);
    }

    // ──────────────── BROWSE MENU ────────────────
    private static void browseMenu(Restaurant restaurant) {
        boolean inMenu = true;
        while (inMenu) {
            menuService.displayMenu(restaurant);
            System.out.println("  1. Add item to cart");
            System.out.println("  2. View cart");
            System.out.println("  0. Back to restaurants");
            int choice = getIntInput("Enter choice: ");
            switch (choice) {
                case 1: addItemToCart(restaurant); break;
                case 2: viewCart();                break;
                case 0: inMenu = false;            break;
                default: System.out.println("✘ Invalid option.");
            }
        }
    }

    // ──────────────── ADD ITEM TO CART ────────────────
    private static void addItemToCart(Restaurant restaurant) {
        int foodId = getIntInput("Enter Food ID to add: ");
        Food food = menuService.getFoodById(restaurant, foodId);
        if (food == null) {
            System.out.println("✘ Food item not found or unavailable.");
            return;
        }
        int qty = getIntInput("Enter quantity: ");
        bookingService.addToCart(food, qty);
    }

    // ──────────────── VIEW CART ────────────────
    private static void viewCart() {
        bookingService.displayCart();
        if (!bookingService.isCartEmpty()) {
            System.out.println("  1. Proceed to Checkout");
            System.out.println("  2. Remove an item");
            System.out.println("  0. Back");
            int choice = getIntInput("Enter choice: ");
            switch (choice) {
                case 1: checkout(); break;
                case 2: removeFromCart(); break;
                case 0: break;
            }
        }
    }

    // ──────────────── REMOVE FROM CART ────────────────
    private static void removeFromCart() {
        int foodId = getIntInput("Enter Food ID to remove: ");
        Restaurant restaurant = bookingService.getSelectedRestaurant();
        if (restaurant == null) return;
        Food food = menuService.getFoodById(restaurant, foodId);
        if (food != null) bookingService.removeFromCart(food);
        else System.out.println("✘ Item not found.");
    }

    // ──────────────── CHECKOUT ────────────────
    private static void checkout() {
        if (bookingService.isCartEmpty()) {
            System.out.println("✘ Your cart is empty. Add items first.");
            return;
        }
        bookingService.displayCart();
        System.out.print("Confirm order? (y/n): ");
        if (!scanner.nextLine().trim().equalsIgnoreCase("y")) {
            System.out.println("Order cancelled.");
            return;
        }
        paymentService.processPayment(
                customerName,
                bookingService.getSelectedRestaurant().getName(),
                bookingService.getCart(),
                bookingService.getCartTotal(),
                scanner
        );
        bookingService.clearCart();
    }

    // ──────────────── ORDER HISTORY ────────────────
    private static void viewOrderHistory() {
        paymentService.displayOrderHistory();
    }

    // ──────────────── HELPERS ────────────────
    private static void printBanner() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║        SWIGGY - Food Delivery        ║");
        System.out.println("║      Order Food, Fast & Easy!        ║");
        System.out.println("╚══════════════════════════════════════╝\n");
    }

    private static void printMainMenu() {
        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("  1. Browse Restaurants & Order");
        System.out.println("  2. View Cart");
        System.out.println("  3. Checkout");
        System.out.println("  4. Order History");
        System.out.println("  5. Exit");
        System.out.println("================================");
    }

    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
