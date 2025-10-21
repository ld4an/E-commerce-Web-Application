package com.example.ecommerceApp.Services.admin;

import com.example.ecommerceApp.Entities.Category;
import com.example.ecommerceApp.Entities.Product;
import com.example.ecommerceApp.Repositories.CategoryRepository;
import com.example.ecommerceApp.Repositories.OrderItemRepository;
import com.example.ecommerceApp.Repositories.ProductRepository;
import com.example.ecommerceApp.dtos.CategoryDTO;
import com.example.ecommerceApp.dtos.ProductDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AdminServiceImpl implements AdminService {
    @Autowired
    private CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;
    public AdminServiceImpl(ProductRepository productRepository, OrderItemRepository orderItemRepository) {
        this.productRepository = productRepository;
        this.orderItemRepository = orderItemRepository;
    }

    @Override
    public Category createCategory(CategoryDTO categoryDTO) {
        Category category = new Category();
        category.setName(categoryDTO.getName());

        if(categoryDTO.getParentId() != null){
            Category parent = categoryRepository.findById(categoryDTO.getParentId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            category.setParent(parent);
        }
        return categoryRepository.save(category);
    }

    @Override
    public Product createProduct(ProductDTO productDTO) {
        Category category = categoryRepository.findById(productDTO.categoryId)
                .orElseThrow(()-> new RuntimeException("Category not found"));

        Product product = Product.builder()
                .name(productDTO.name)
                .description(productDTO.description)
                .price(BigDecimal.valueOf(productDTO.price))
                .stock(productDTO.stock)
                .category(category)
                .build();
        return productRepository.save(product);
    }
    @Override
    public Product updateProduct(Long id, ProductDTO dto) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(BigDecimal.valueOf(dto.getPrice()));
        product.setStock(dto.getStock());
        product.setImageUrl(dto.getImageUrl());

        if (dto.getCategoryId() != null) {
            Category category = categoryRepository.findById(dto.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            product.setCategory(category);
        }

        return productRepository.save(product);
    }
    @Override
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        boolean isInOrders = orderItemRepository.existsByProductId(id);  // vezi pasul 4

        if (isInOrders) {
            product.setDeleted(true);
            productRepository.save(product);
        } else {
            productRepository.delete(product);  // hard delete
        }
    }


}
