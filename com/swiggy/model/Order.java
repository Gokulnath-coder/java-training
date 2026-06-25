package com.swiggy.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class Order {
    private int orderId;
    private String customerName;
    private String restaurantName;
    private Map<Food, Integer> items;  // Food -> Quantity
    private double totalAmount;
    private String status;
    private String paymentMethod;
    private LocalDateTime orderTime;

    public Order(int orderId, String customerName, String restaurantName,
                 Map<Food, Integer> items, double totalAmount, String paymentMethod) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.restaurantName = restaurantName;
        this.items = items;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
        this.status = "CONFIRMED";
        this.orderTime = LocalDateTime.now();
    }

    // Getters
    public int getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getRestaurantName() { return restaurantName; }
    public Map<Food, Integer> getItems() { return items; }
    public double getTotalAmount() { return totalAmount; }
    public String getStatus() { return status; }
    public String getPaymentMethod() { return paymentMethod; }

    public void setStatus(String status) { this.status = status; }

    public void printReceipt() {
        System.out.println("\n========================================");
        System.out.println("         SWIGGY ORDER RECEIPT           ");
        System.out.println("========================================");
        System.out.println("Order ID     : #" + orderId);
        System.out.println("Customer     : " + customerName);
        System.out.println("Restaurant   : " + restaurantName);
        System.out.println("Order Time   : " + orderTime.format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm")));
        System.out.println("----------------------------------------");
        System.out.println("ITEMS ORDERED:");
        items.forEach((food, qty) ->
                System.out.printf("  %-22s x%d  Rs. %.2f%n", food.getName(), qty, food.getPrice() * qty));
        System.out.println("----------------------------------------");
        System.out.printf("TOTAL AMOUNT : Rs. %.2f%n", totalAmount);
        System.out.println("PAYMENT      : " + paymentMethod);
        System.out.println("STATUS       : " + status);
        System.out.println("========================================\n");
    }
}
