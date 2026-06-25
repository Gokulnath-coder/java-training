package com.swiggy.service;

import com.swiggy.model.Food;
import com.swiggy.model.Order;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class PaymentService {

    private List<Order> orderHistory;
    private int orderCounter;

    public PaymentService() {
        this.orderHistory = new ArrayList<>();
        this.orderCounter = 1001;
    }

    public Order processPayment(String customerName, String restaurantName,
                                Map<Food, Integer> cart, double totalAmount, Scanner scanner) {

        System.out.println("\n========== PAYMENT ==========");
        System.out.printf("  Amount Payable: Rs. %.2f%n%n", totalAmount);
        System.out.println("  Choose Payment Method:");
        System.out.println("  1. UPI");
        System.out.println("  2. Credit / Debit Card");
        System.out.println("  3. Cash on Delivery");
        System.out.println("  4. Swiggy Wallet");
        System.out.print("\n  Enter choice: ");

        String paymentMethod;
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            switch (choice) {
                case 1:
                    paymentMethod = processUPI(scanner);
                    break;
                case 2:
                    paymentMethod = processCard(scanner);
                    break;
                case 3:
                    paymentMethod = "Cash on Delivery";
                    System.out.println("  ✔ Cash on Delivery selected.");
                    break;
                case 4:
                    paymentMethod = processWallet(totalAmount);
                    break;
                default:
                    System.out.println("  ✘ Invalid choice. Defaulting to Cash on Delivery.");
                    paymentMethod = "Cash on Delivery";
            }
        } catch (NumberFormatException e) {
            System.out.println("  ✘ Invalid input. Defaulting to Cash on Delivery.");
            paymentMethod = "Cash on Delivery";
        }

        // Create Order
        Order order = new Order(orderCounter++, customerName, restaurantName,
                                cart, totalAmount, paymentMethod);
        orderHistory.add(order);

        simulateProcessing();
        System.out.println("\n  ✔ Payment Successful! Order Confirmed.");
        order.printReceipt();
        return order;
    }

    private String processUPI(Scanner scanner) {
        System.out.print("  Enter UPI ID (e.g. name@upi): ");
        String upiId = scanner.nextLine().trim();
        System.out.println("  ✔ UPI Payment initiated to: " + upiId);
        return "UPI (" + upiId + ")";
    }

    private String processCard(Scanner scanner) {
        System.out.print("  Enter last 4 digits of card: ");
        String last4 = scanner.nextLine().trim();
        System.out.println("  ✔ Card ending in " + last4 + " charged.");
        return "Card (****" + last4 + ")";
    }

    private String processWallet(double amount) {
        System.out.printf("  ✔ Rs. %.2f deducted from Swiggy Wallet.%n", amount);
        return "Swiggy Wallet";
    }

    private void simulateProcessing() {
        System.out.print("\n  Processing payment");
        for (int i = 0; i < 3; i++) {
            try {
                Thread.sleep(500);
                System.out.print(".");
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void displayOrderHistory() {
        if (orderHistory.isEmpty()) {
            System.out.println("\n  No orders placed yet.\n");
            return;
        }
        System.out.println("\n========== ORDER HISTORY ==========");
        orderHistory.forEach(order -> {
            System.out.printf("  Order #%d | %s | Rs. %.2f | %s | %s%n",
                    order.getOrderId(), order.getRestaurantName(),
                    order.getTotalAmount(), order.getPaymentMethod(), order.getStatus());
        });
        System.out.println("===================================\n");
    }

    public List<Order> getOrderHistory() {
        return orderHistory;
    }
}
