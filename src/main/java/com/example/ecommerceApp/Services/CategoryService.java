package com.example.ecommerceApp.Services;

import com.example.ecommerceApp.Entities.Category;
import com.example.ecommerceApp.Entities.Product;

import java.util.List;
import java.util.Optional;

public interface CategoryService {
    List<Category>getAllCategories();
    Optional<Category> getCategoryById(Long id);
    List<Category> getSubcategories(Long parentId);
    Category createCategory(Category category);
    void deleteCategory(Long id);
}
