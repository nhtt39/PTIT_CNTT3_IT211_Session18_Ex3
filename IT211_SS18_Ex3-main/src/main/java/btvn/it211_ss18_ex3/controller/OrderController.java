package btvn.it211_ss18_ex3.controller;

import btvn.it211_ss18_ex3.dto.CreateOrderRequest;
import btvn.it211_ss18_ex3.dto.UpdateOrderStatusRequest;
import btvn.it211_ss18_ex3.entity.Order;
import btvn.it211_ss18_ex3.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // CUSTOMER đặt hàng
    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody CreateOrderRequest request) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(orderService.createOrder(request));
    }

    // CUSTOMER xem lịch sử đơn của mình
    @GetMapping("/my")
    public ResponseEntity<?> getMyOrders() {
        return ResponseEntity.ok(orderService.getMyOrders());
    }

    // STAFF hoặc ADMIN xem tất cả đơn
    @GetMapping
    public ResponseEntity<?> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    // STAFF cập nhật trạng thái đơn
    @PutMapping("/{id}/status")
    public ResponseEntity<Order> updateStatus(
            @PathVariable Long id,
            @RequestBody UpdateOrderStatusRequest request
    ) {
        return ResponseEntity.ok(orderService.updateStatus(id, request));
    }
}