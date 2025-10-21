package com.example.ecommerceApp.Services;

import com.example.ecommerceApp.Entities.Order;
import com.example.ecommerceApp.dtos.CartItemDTO;
import jakarta.transaction.Transactional;

import java.util.List;

public interface OrderService {
    Order placeOrder(Long userId);
    List<Order> getOrdersByUserId(Long userId);

    @Transactional
    void checkout(List<CartItemDTO> cartItems, String username);

}
