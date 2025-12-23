package com.example.Expense.Tracker.Repository;

import com.example.Expense.Tracker.Entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    // Find all expenses for a specific user
    List<Expense> findByUserUserId(Long userId);

    // Find all expenses for a specific category
    List<Expense> findByCategoriesCategoryId(Long categoryId);

    List<Expense> findByDescriptionContainingIgnoreCase(String keyword);
}
