package com.example.ecommerceApp.Services;
import com.example.ecommerceApp.Entities.Product;
import com.example.ecommerceApp.dtos.ProductDTO;

import java.util.List;
import java.util.Optional;


public interface ProductService {
    List<Product> getAllProducts();
    Optional<Product> getProductById(Long id);
    List<Product> getProductsByCategory(Long categoryId);

    List<Product> getAllAvailableProducts();
}
