package btvn.it211_ss18_ex3.repository;

import btvn.it211_ss18_ex3.entity.Order;
import btvn.it211_ss18_ex3.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser(User user);
}