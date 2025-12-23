package com.example.Expense.Tracker.Controller;

import com.example.Expense.Tracker.Entity.Expense;
import com.example.Expense.Tracker.Entity.User;
import com.example.Expense.Tracker.Repository.UserRepository;
import com.example.Expense.Tracker.Service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expense")
@CrossOrigin(origins = "http://localhost:5173")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @Autowired
    private UserRepository userRepository;

    // ✅ Create expense with authenticated user
    @PostMapping
    public ResponseEntity<Expense> createExpense(@RequestBody Expense expense, Authentication authentication) {
        // Get logged-in user
        String userEmail = authentication.getName();
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found: " + userEmail));

        Expense savedExpense = expenseService.createExpense(expense, user);
        return ResponseEntity.ok(savedExpense);
    }

    // ✅ Get all expenses
    @GetMapping
    public ResponseEntity<List<Expense>> getAllExpenses() {
        return ResponseEntity.ok(expenseService.getAllExpenses());
    }

    // ✅ Get expense by ID
    @GetMapping("/{expenseId}")
    public ResponseEntity<Expense> getExpenseById(@PathVariable Long expenseId) {
        return ResponseEntity.ok(expenseService.getExpenseById(expenseId));
    }

    // ✅ Update expense
    @PutMapping("/{expenseId}")
    public ResponseEntity<Expense> updateExpense(@PathVariable Long expenseId, @RequestBody Expense expense) {
        return ResponseEntity.ok(expenseService.updateExpense(expenseId, expense));
    }

    // ✅ Delete expense
    @DeleteMapping("/{expenseId}")
    public ResponseEntity<String> deleteExpense(@PathVariable Long expenseId) {
        expenseService.deleteExpense(expenseId);
        return ResponseEntity.ok("Expense Deleted Successfully!");
    }

    // ✅ Get expenses by user ID
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Expense>> getExpenseByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(expenseService.getExpensesByUserId(userId));
    }

    // ✅ Get expenses by category ID
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<Expense>> getExpenseByCategoryId(@PathVariable Long categoryId) {
        return ResponseEntity.ok(expenseService.getExpensesByCategory(categoryId));
    }

    // ✅ Search expenses by keyword
    @GetMapping("/search")
    public ResponseEntity<?> searchExpenses(@RequestParam String keyword) {
        List<Expense> expenses = expenseService.searchExpenseByDescription(keyword);
        if (expenses.isEmpty()) {
            return ResponseEntity.ok("No expenses found matching the keyword: " + keyword);
        }
        return ResponseEntity.ok(expenses);
    }
}
