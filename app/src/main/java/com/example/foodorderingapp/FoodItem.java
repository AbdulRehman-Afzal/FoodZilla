package com.example.foodorderingapp;

public class FoodItem {
    private int id;
    private String name;
    private int price;
    private int imageResId;

    private int quantity = 0;

    private boolean isSelected = false;

    public FoodItem(int id, String name, int price, int imageResId) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.imageResId = imageResId;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getPrice() { return price; }
    public int getImageResId() { return imageResId; }

    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isSelected() {
        return isSelected;
    }

    public void setSelected(boolean selected) {
        isSelected = selected;
    }
}
