package btvn.it211_ss18_ex3.repository;

import btvn.it211_ss18_ex3.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}