package com.example.foodorderingapp;

public class Order {
    private int id;
    private String userEmail;
    private String items;
    private int total;

    public Order(int id, String userEmail, String items, int total) {
        this.id = id;
        this.userEmail = userEmail;
        this.items = items;
        this.total = total;
    }

    public int getId() {
        return id;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public String getItems() {
        return items;
    }

    public int getTotal() {
        return total;
    }
}
