package com.example.ecommerceApp.Services;

import com.example.ecommerceApp.Entities.CartItem;
import com.example.ecommerceApp.Entities.Product;
import com.example.ecommerceApp.Entities.User;
import com.example.ecommerceApp.Repositories.CartItemRepository;
import com.example.ecommerceApp.Repositories.ProductRepository;
import com.example.ecommerceApp.Repositories.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CartItemServiceImpl implements CartItemService {
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Override
    public List<CartItem> getCartItemsByUserId(Long userId) {
        return cartItemRepository.findByUser_Id(userId);
    }

    @Override
    public Optional<CartItem> getCartItem(Long userId, Long productId) {
        return cartItemRepository.findByUser_IdAndProduct_Id(userId, productId);
    }

    @Override
    public CartItem addOrUpdateCartItem(Long userId, Long productId, int quantity) {
        User user = userRepository.findById(userId).orElseThrow(() -> new EntityNotFoundException("User not found"));
        Product product = productRepository.findById(productId).orElseThrow(() -> new EntityNotFoundException("Product not found"));

        CartItem item = cartItemRepository.findByUser_IdAndProduct_Id(userId, productId)
                .orElse(CartItem.builder()
                        .user(user)
                        .product(product)
                        .quantity(0)
                        .build());

        item.setQuantity(item.getQuantity() + quantity);
        return cartItemRepository.save(item);
    }

    @Override
    public void removeCartItem(Long userId, Long productId) {
        cartItemRepository.findByUser_IdAndProduct_Id(userId, productId)
                .ifPresent(cartItemRepository::delete);

    }

    @Override
    public void clearCart(Long userId) {
        List<CartItem> cartItemList = cartItemRepository.findByUser_Id(userId);
        cartItemRepository.deleteAll(cartItemList);
    }
}
