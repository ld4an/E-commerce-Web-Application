package com.example.ecommerceApp.Controllers;

import com.example.ecommerceApp.Entities.CartItem;
import com.example.ecommerceApp.Services.CartItemService;
import com.example.ecommerceApp.Services.OrderService;
import com.example.ecommerceApp.dtos.CartItemDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/cart")
@RequiredArgsConstructor
public class CartItemController {
    private final CartItemService cartItemService;
    private final OrderService orderService;
    @GetMapping("/{userId}")
    public ResponseEntity<List<CartItem>> getCart(@PathVariable Long userId) {
        return ResponseEntity.ok(cartItemService.getCartItemsByUserId(userId));
    }

    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(@RequestParam Long userId, @RequestParam Long productId,@RequestParam(defaultValue = "1") int quantity) {
        return ResponseEntity.ok(cartItemService.addOrUpdateCartItem(userId, productId, quantity));
    }

    @DeleteMapping("/remove")
    public ResponseEntity<Void> removeFromCart(@RequestParam Long userId, @RequestParam Long productId) {
        cartItemService.removeCartItem(userId, productId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/clear/{userId}")
    public ResponseEntity<Void> clearCart(@PathVariable Long userId) {
        cartItemService.clearCart(userId);
        return ResponseEntity.noContent().build();
    }
    @CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
    @PostMapping("/checkout")
    public ResponseEntity<?> checkout(@RequestBody List<CartItemDTO> cartItems,
                                      Principal principal) {
        orderService.checkout(cartItems, principal.getName());
        return ResponseEntity.ok(Map.of("message","Order placed successfully."));
    }

}
