package com.example.ecommerceApp.dtos;

import lombok.Data;

@Data
public class CartItemDTO {
    private Long productId;
    private int quantity;
}
