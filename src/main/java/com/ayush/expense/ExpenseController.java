package com.ayush.expense;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.HttpClientErrorException.BadRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
public class ExpenseController {

    private final ExpenseManager manager;

    public ExpenseController(ExpenseManager manager) {
        this.manager = manager;
    }

    @GetMapping("/expenses")
    public List<Expense> allExpenses() {
        return manager.getAll();
    }

    @GetMapping("/grand-total")
    public double getGrandTotal() {
        return manager.getGrandTotal();
    }

    @GetMapping("/search")
    public List<Expense> search(@RequestParam String word) {
        return manager.search(word);
    }

    @PostMapping("/expenses")
    public ResponseEntity<String> add(@RequestParam String name, @RequestParam double price, @RequestParam int qty, @RequestParam String category) {
        try {
            Expense e;
            if (category.equals("Food")) {
                e = new FoodExpense(name, price, qty);
            } else if(category.equals("Travel")) {
                e = new TravelExpense(name, price, qty);
            } else if(category.equals("Shopping")) {
                e = new ShoppingExpense(name, price, qty);
            } else {
                e = new Expense(name, price, qty);
            }
            manager.addExpense(e);
            return ResponseEntity.ok("Added "+name);
        } catch(IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }

    @DeleteMapping("/expenses/{number}")
    public ResponseEntity<String> delete(@PathVariable int number) {
        try {
            manager.removeExpense(number);
            return ResponseEntity.ok("Deleted");
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
     
}
