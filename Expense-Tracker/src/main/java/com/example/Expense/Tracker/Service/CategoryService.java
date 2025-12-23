package com.example.Expense.Tracker.Service;

import com.example.Expense.Tracker.Entity.Categories;
import com.example.Expense.Tracker.Repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public Categories createCategory(Categories categories){
        return categoryRepository.save(categories);
    }

    public List<Categories> getAllCategories(){
        return categoryRepository.findAll();
    }

    public Categories getCategoryById(Long categoryId){
        return categoryRepository.findById(categoryId)
                .orElseThrow(()-> new RuntimeException("The category not found for the category ID : "+ categoryId));
    }

    public Categories updateCategory(Long categoryId, Categories categoryDetails){
        Categories category = getCategoryById(categoryId);
        category.setName(categoryDetails.getName());
        category.setDescription(categoryDetails.getDescription()); // ✅ update description
        return categoryRepository.save(category);
    }


    public void deleteCategoryById(Long categoryId){
       Categories category = getCategoryById(categoryId);
       categoryRepository.delete(category);
    }
}
