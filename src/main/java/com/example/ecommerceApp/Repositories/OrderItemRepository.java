package com.example.ecommerceApp.Repositories;
import com.example.ecommerceApp.Entities.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    boolean existsByProductId(Long productId);
}
