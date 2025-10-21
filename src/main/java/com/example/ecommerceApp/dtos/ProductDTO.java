package com.example.ecommerceApp.dtos;

import lombok.Data;

@Data
public class ProductDTO {
    public String name;
    public String description;
    public Double price;
    public Integer stock;
    public Long categoryId;
    public String imageUrl;

}
