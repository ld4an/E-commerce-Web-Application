package com.example.ecommerceApp.Services.admin;

import com.example.ecommerceApp.Entities.Category;
import com.example.ecommerceApp.Entities.Product;
import com.example.ecommerceApp.dtos.CategoryDTO;
import com.example.ecommerceApp.dtos.ProductDTO;

public interface AdminService {
    Category createCategory(CategoryDTO categoryDTO);

    Product createProduct(ProductDTO productDTO);

    Product updateProduct(Long id, ProductDTO dto);

    void deleteProduct(Long id);
}
