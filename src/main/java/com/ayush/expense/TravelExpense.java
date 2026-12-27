package com.ayush.expense;

public class TravelExpense extends Expense {
    public TravelExpense(String name, double price, int qty) {
        super(name, price, qty);
    }

    @Override
    public String getCategory() {
        return "Travel";
    }

    @Override
    public double getTotal() {
        return (super.getTotal()+20.0);
    }
}