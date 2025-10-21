package com.example.ecommerceApp.Services;

import com.example.ecommerceApp.Entities.Product;
import com.example.ecommerceApp.Repositories.CategoryRepository;
import com.example.ecommerceApp.Repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findByDeletedFalse();
    }

    @Override
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    @Override
    public List<Product> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategoryIdAndDeletedFalse(categoryId);
    }
    @Override
    public List<Product> getAllAvailableProducts() {
        return productRepository.findByDeletedFalse();
    }

}
