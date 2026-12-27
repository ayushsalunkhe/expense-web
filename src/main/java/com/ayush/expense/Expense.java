package com.ayush.expense;

public class Expense {
    private int id;
    private String name;
    private double price;
    private int qty;

    public Expense(String name, double price, int qty) {
        this.name = name;
        setPrice(price);
        setQty(qty);
    }

    public double getTotal() {
        return price*qty;
    }

    public void display() {
        System.out.println("["+getCategory()+"] "+name+" | "+price+" X "+qty+" = "+getTotal());
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQty() {
        return qty;
    }

    public void setPrice(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price cannot be zero or negative");
        } else {
            this.price = price;
        }
    }

    public void setQty(int qty) {
        if (qty < 1) {
            throw new IllegalArgumentException("Quantity must be atleast 1");
        } else {
            this.qty = qty;
        }
    }

    public String getCategory() {
        return "General";
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

}
