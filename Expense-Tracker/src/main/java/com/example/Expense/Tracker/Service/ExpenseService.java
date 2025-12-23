package com.example.Expense.Tracker.Service;

import com.example.Expense.Tracker.Entity.Categories;
import com.example.Expense.Tracker.Entity.Expense;
import com.example.Expense.Tracker.Entity.User;
import com.example.Expense.Tracker.Repository.CategoryRepository;
import com.example.Expense.Tracker.Repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    // ✅ Create expense with user and category
    public Expense createExpense(Expense expense, User user) {
        if (expense.getCategories() != null && expense.getCategories().getCategoryId() != null) {
            Categories category = categoryRepository.findById(expense.getCategories().getCategoryId())
                    .orElseThrow(() -> new RuntimeException(
                            "Category not found with ID: " + expense.getCategories().getCategoryId()));
            expense.setCategories(category); // attach managed category
        } else {
            throw new RuntimeException("Category is required");
        }

        // Attach authenticated user
        expense.setUser(user);

        return expenseRepository.save(expense);
    }

    // ✅ Get all expenses
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    // ✅ Get expense by ID
    public Expense getExpenseById(Long expenseId) {
        return expenseRepository.findById(expenseId)
                .orElseThrow(() -> new RuntimeException("Expense not found with id: " + expenseId));
    }

    // ✅ Update existing expense
    public Expense updateExpense(Long expenseId, Expense updatedExpense) {
        return expenseRepository.findById(expenseId).map(expense -> {
            expense.setAmount(updatedExpense.getAmount());
            expense.setCategories(updatedExpense.getCategories());
            expense.setDate(updatedExpense.getDate());
            expense.setDescription(updatedExpense.getDescription());
            return expenseRepository.save(expense);
        }).orElseThrow(() -> new RuntimeException("Expense not found with id: " + expenseId));
    }

    // ✅ Delete expense
    public void deleteExpense(Long expenseId) {
        Expense expense = getExpenseById(expenseId);
        expenseRepository.delete(expense);
    }

    // ✅ Find expenses by user
    public List<Expense> getExpensesByUserId(Long userId) {
        return expenseRepository.findByUserUserId(userId);
    }

    // ✅ Find expenses by category
    public List<Expense> getExpensesByCategory(Long categoryId) {
        return expenseRepository.findByCategoriesCategoryId(categoryId);
    }

    // ✅ Search expenses by description
    public List<Expense> searchExpenseByDescription(String description) {
        return expenseRepository.findByDescriptionContainingIgnoreCase(description);
    }
}
