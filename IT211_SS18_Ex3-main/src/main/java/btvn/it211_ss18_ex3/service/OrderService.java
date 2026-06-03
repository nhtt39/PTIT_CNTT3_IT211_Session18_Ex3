package btvn.it211_ss18_ex3.service;

import btvn.it211_ss18_ex3.dto.CreateOrderItemRequest;
import btvn.it211_ss18_ex3.dto.CreateOrderRequest;
import btvn.it211_ss18_ex3.dto.UpdateOrderStatusRequest;
import btvn.it211_ss18_ex3.entity.Order;
import btvn.it211_ss18_ex3.entity.OrderItem;
import btvn.it211_ss18_ex3.entity.Product;
import btvn.it211_ss18_ex3.entity.User;
import btvn.it211_ss18_ex3.repository.OrderRepository;
import btvn.it211_ss18_ex3.repository.ProductRepository;
import btvn.it211_ss18_ex3.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public Order createOrder(CreateOrderRequest request) {
        User currentUser = getCurrentUser();

        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Đơn hàng phải có ít nhất 1 sản phẩm");
        }

        Order order = Order.builder()
                .user(currentUser)
                .createdDate(LocalDateTime.now())
                .status("PENDING")
                .totalMoney(BigDecimal.ZERO)
                .orderItems(new ArrayList<>())
                .build();

        BigDecimal totalMoney = BigDecimal.ZERO;

        for (CreateOrderItemRequest itemRequest : request.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.NOT_FOUND,
                            "Không tìm thấy sản phẩm id = " + itemRequest.getProductId()
                    ));

            if (itemRequest.getQuantity() == null || itemRequest.getQuantity() <= 0) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Số lượng sản phẩm phải lớn hơn 0");
            }

            BigDecimal priceBuy = product.getPrice();
            BigDecimal itemTotal = priceBuy.multiply(BigDecimal.valueOf(itemRequest.getQuantity()));

            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(itemRequest.getQuantity())
                    .priceBuy(priceBuy)
                    .build();

            order.getOrderItems().add(orderItem);
            totalMoney = totalMoney.add(itemTotal);
        }

        order.setTotalMoney(totalMoney);

        return orderRepository.save(order);
    }

    public List<Order> getMyOrders() {
        User currentUser = getCurrentUser();
        return orderRepository.findByUser(currentUser);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order updateStatus(Long id, UpdateOrderStatusRequest request) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Không tìm thấy đơn hàng"));

        order.setStatus(request.getStatus());

        return orderRepository.save(order);
    }

    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User chưa đăng nhập"));
    }
}