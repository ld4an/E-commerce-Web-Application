package com.example.ecommerceApp.Controllers;

import com.example.ecommerceApp.Entities.Category;
import com.example.ecommerceApp.Entities.Product;
import com.example.ecommerceApp.Services.admin.AdminService;
import com.example.ecommerceApp.dtos.CategoryDTO;
import com.example.ecommerceApp.dtos.ProductDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    @Autowired
    private AdminService adminService;
    @PostMapping("/categories")
    public ResponseEntity<Category> createCategory(@RequestBody CategoryDTO categoryDTO) {
        Category createdCategory = adminService.createCategory(categoryDTO);
        return ResponseEntity.ok(createdCategory);
    }
    @PostMapping("/products")
    public ResponseEntity<Product> createProduct(@RequestBody ProductDTO productDTO) {
        return ResponseEntity.ok(adminService.createProduct(productDTO));
    }
    @PutMapping("/products/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody ProductDTO productDTO) {
        Product updatedProduct = adminService.updateProduct(id, productDTO);
        return ResponseEntity.ok(updatedProduct);
    }
    @DeleteMapping("/products/{id}")
    public ResponseEntity<Product> deleteProduct(@PathVariable Long id) {
        adminService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<String> handleDeleteError(DataIntegrityViolationException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body("Cannot delete product because it has existing orders.");
    }
}
