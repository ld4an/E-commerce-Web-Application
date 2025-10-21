package com.example.ecommerceApp.Repositories;

import com.example.ecommerceApp.Entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByNameContainingIgnoreCase(String name);
    List<Product> findByCategory_Id(Long categoryId);
    List<Product> findByDeletedFalse();
    boolean existsByIdAndDeletedFalse(Long id);
    List<Product> findByCategoryIdAndDeletedFalse(Long categoryId);
}
