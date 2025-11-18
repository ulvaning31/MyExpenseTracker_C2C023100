package com.example.myexpensetracker_100;

import java.io.Serializable;
import java.util.UUID;

public class Expense implements Serializable{
    private String id;
    private String name;
    private double amount;
    private String category;
    private String date;

    // Constructor default
    public Expense() {
        this.id = UUID.randomUUID().toString();
    }

    // Constructor dengan parameter
    public Expense(String name, double amount, String category, String date) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.amount = amount;
        this.category = category;
        this.date = date;
    }

    // Getters dan Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}

