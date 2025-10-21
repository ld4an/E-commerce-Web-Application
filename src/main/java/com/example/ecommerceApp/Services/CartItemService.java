package com.example.ecommerceApp.Services;

import com.example.ecommerceApp.Entities.CartItem;

import java.util.List;
import java.util.Optional;

public interface CartItemService {
    List<CartItem> getCartItemsByUserId(Long userId);
    Optional<CartItem> getCartItem(Long userId, Long productId);
    CartItem addOrUpdateCartItem(Long userId, Long productId, int quantity);
    void removeCartItem(Long userId, Long productId);
    void clearCart(Long userId);
}
