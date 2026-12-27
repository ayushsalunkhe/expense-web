package com.ayush.expense;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import javax.management.RuntimeErrorException;
import javax.sql.DataSource;
import org.springframework.stereotype.Service;

@Service
public class ExpenseManager {

    private final DataSource dataSource;

    public ExpenseManager(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<Expense> getAll() {
        List<Expense> expenses = new ArrayList<>();
        String sql = "SELECT id, category, name, price, qty FROM expenses ORDER BY id";
        try (Connection con = dataSource.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String cat = rs.getString("category");
                String name = rs.getString("name");
                double price = rs.getDouble("price");
                int qty = rs.getInt("qty");

                Expense e;
                if (cat.equals("Food")) {
                    e = new FoodExpense(name, price, qty);
                } else if (cat.equals("Travel")) {
                    e = new TravelExpense(name, price, qty);
                } else if (cat.equals("Shopping")) {
                    e = new ShoppingExpense(name, price, qty);
                } else {
                    e = new Expense(name, price, qty);
                }
                e.setId(rs.getInt("id"));
                expenses.add(e);
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Database error", ex);
        }
        return expenses;
    }

    public void addExpense(Expense e) {

        String sql = "INSERT INTO expenses(category, name, price, qty) VALUES(?, ?, ?, ?)";
        try(Connection con = dataSource.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, e.getCategory());
            ps.setString(2, e.getName());
            ps.setDouble(3, e.getPrice());
            ps.setInt(4, e.getQty());
            ps.executeUpdate();
        } catch(SQLException ex) {
            throw new RuntimeException("Databse Error", ex);
        }

    }

    public void removeExpense(int id) {
        
        String sql = "DELETE FROM expenses WHERE id=?";
        try(Connection con = dataSource.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            int rows = ps.executeUpdate();
            if (rows == 0) {
                throw new IllegalArgumentException("No Expense with id "+id);
            }
        } catch (SQLException ex) {
            throw new RuntimeException("Database Error", ex);
        }

    }

    public double getGrandTotal() {
        return getAll().stream().mapToDouble(e -> e.getTotal()).sum();
    }

    public List<Expense> search(String word) {
        return getAll().stream()
        .filter(e -> e.getName().toLowerCase().contains(word.toLowerCase()))
        .toList();
    }


}
