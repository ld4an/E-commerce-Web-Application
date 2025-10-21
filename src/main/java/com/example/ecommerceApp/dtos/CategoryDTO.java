package com.example.ecommerceApp.dtos;

import com.example.ecommerceApp.Entities.Category;
import com.example.ecommerceApp.Entities.Product;

import lombok.Data;

import java.util.List;
@Data
public class CategoryDTO {
    private Long parentId;
    private String name;
}
