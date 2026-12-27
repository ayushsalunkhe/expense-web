package com.ayush.expense;

public class FoodExpense extends Expense implements taxable {

    public FoodExpense (String name, double price, int qty) {
        super(name, price, qty);
    }

    @Override
    public double getTax() {
        return super.getTotal() * 5/100;
    }

    @Override
    public String getCategory() {
        return "Food";
    }

    @Override
    public double getTotal() {
        return super.getTotal() + getTax();
    }

}
