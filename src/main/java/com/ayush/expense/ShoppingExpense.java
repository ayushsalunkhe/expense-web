package com.ayush.expense;

public class ShoppingExpense extends Expense implements taxable {

    public ShoppingExpense (String name, double price, int qty) {
        super(name, price, qty);
    }

    @Override
    public double getTax() {
        return super.getTotal() * 18/100;
    }

    @Override
    public String getCategory() {
        return "Shopping";
    }

    @Override
    public double getTotal() {
        return super.getTotal() + getTax();
    }

}
