package com.examly.springapp.controller;

import com.examly.springapp.dto.OrderCreateRequest;
import com.examly.springapp.dto.StatusUpdateRequest;
import com.examly.springapp.model.Order;
import com.examly.springapp.model.OrderItem;
import com.examly.springapp.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "https://8081-efaefacbccfcfbfbbecccacdebffbedece.premiumproject.examly.io")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> createOrder(@RequestBody OrderCreateRequest request) {
        Order createdOrder = orderService.createOrder(request);
        if (createdOrder == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("message", "Order not created"));
        }
        // Build manual response map
        Map<String, Object> response = new HashMap<>();
        response.put("id", createdOrder.getId());
        response.put("customerName", createdOrder.getCustomerName());
        response.put("customerEmail", createdOrder.getCustomerEmail());
        response.put("shippingAddress", createdOrder.getShippingAddress());
        response.put("totalAmount", createdOrder.getTotalAmount());
        response.put("status", createdOrder.getStatus());
        response.put("orderDate", createdOrder.getOrderDate());
        List<Map<String, Object>> orderItems = new ArrayList<>();
        for (OrderItem item : createdOrder.getOrderItems()) {
            Map<String, Object> itemMap = new HashMap<>();
            itemMap.put("productId", item.getProduct().getId());
            itemMap.put("quantity", item.getQuantity());
            itemMap.put("priceAtPurchase", item.getPriceAtPurchase());
            orderItems.add(itemMap);
        }
        response.put("orderItems", orderItems);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> updateOrderStatus(@PathVariable Long id, @RequestBody StatusUpdateRequest request) {
        try {
            String status = request.getStatus();
            if (!List.of("PENDING", "SHIPPED", "DELIVERED", "CANCELLED").contains(status)) {
                throw new IllegalArgumentException("Invalid status");
            }
            Order updated = orderService.updateOrderStatus(id, status);
            return ResponseEntity.ok(Map.of("id", updated.getId(), "status", updated.getStatus()));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(new ErrorResponse("Invalid status"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse("Order not found"));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateOrder(@PathVariable Long id, @RequestBody OrderCreateRequest request) {
        try {
            return ResponseEntity.ok(orderService.updateOrder(id, request));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse("Order not found"));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOrder(@PathVariable Long id) {
        if (orderService.deleteOrder(id)) {
            return ResponseEntity.ok(Map.of("message", "Order deleted"));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ErrorResponse("Order not found"));
    }

    // Error response record
    record ErrorResponse(String message) {
    }
}
