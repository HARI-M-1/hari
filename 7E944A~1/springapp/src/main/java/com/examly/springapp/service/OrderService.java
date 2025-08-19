// package com.examly.springapp.service;
// import com.examly.springapp.dto.OrderCreateRequest;
// import com.examly.springapp.dto.OrderItemCreateRequest;
// import com.examly.springapp.model.Order;
// import com.examly.springapp.model.OrderItem;
// import com.examly.springapp.model.Product;
// import com.examly.springapp.repository.OrderRepository;
// import com.examly.springapp.repository.ProductRepository;

// import org.hibernate.query.Page;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.data.domain.PageRequest;
// import org.springframework.stereotype.Service;
// import java.time.LocalDateTime;
// import java.util.*;
// @Service
// public class OrderService {
//     @Autowired
//     private OrderRepository orderRepo;
//     @Autowired
//     private ProductRepository productRepo;
//     public Order createOrder(OrderCreateRequest request) {
//         Order order = Order.builder()
//         .customerName(request.getCustomerName())
//         .customerEmail(request.getCustomerEmail())
//         .shippingAddress(request.getShippingAddress())
//         .status("PENDING")
//         .orderDate(LocalDateTime.now())
//         .orderItems(new ArrayList<>())
//         .build();
//         double total = 0;
//         for (OrderItemCreateRequest itemReq : request.getOrderItems()) {
//             Product product = productRepo.findById(itemReq.getProductId())
//             .orElseThrow(() -> new RuntimeException("Product not found"));
//             if (product.getStockQuantity() < itemReq.getQuantity()) {
//                 throw new RuntimeException("Insufficient stock");
//             }
//             product.setStockQuantity(product.getStockQuantity() - itemReq.getQuantity());
//             productRepo.save(product);
//             OrderItem orderItem = OrderItem.builder()
//             .order(order)
//             .product(product)
//             .quantity(itemReq.getQuantity())
//             .priceAtPurchase(product.getPrice())
//             .build();
//             order.getOrderItems().add(orderItem);
//             total += product.getPrice() * itemReq.getQuantity();
//         }
//         order.setTotalAmount(total);
//         return orderRepo.save(order);
//     }
//     public List<Order> getAllOrders() {
//         return orderRepo.findAll();
//     }
//     public Order getOrderById(Long id) {
//         return orderRepo.findById(id)
//         .orElseThrow(() -> new RuntimeException("Order not found"));
//     }
//     public Order updateOrderStatus(Long id, String status) {
//         Order order = orderRepo.findById(id)
//         .orElseThrow(() -> new RuntimeException("Order not found"));
//         if (!List.of("PENDING", "SHIPPED", "DELIVERED", "CANCELLED").contains(status)) {
//             throw new IllegalArgumentException("Invalid status");
//         }
//         order.setStatus(status);
//         return orderRepo.save(order);
//     }
//     public boolean deleteOrder(Long id) {
//        if (!orderRepo.existsById(id)) {
//             return false;
//         }
//         orderRepo.deleteById(id);
//         return true;
//     }
//     public Order updateStatus(Long id, String status) {
//         return updateOrderStatus(id, status);
//     }
//     public Order updateOrder(Long id, OrderCreateRequest request) {
//         Order existingOrder = orderRepo.findById(id)
//         .orElseThrow(() -> new RuntimeException("Order not found"));
//         // Update basic fields
//         existingOrder.setCustomerName(request.getCustomerName());
//         existingOrder.setCustomerEmail(request.getCustomerEmail());
//         existingOrder.setShippingAddress(request.getShippingAddress());
//         existingOrder.setOrderDate(request.getOrderDate() != null ? request.getOrderDate() : existingOrder.getOrderDate());
//         existingOrder.setStatus(request.getStatus());
//         // Clear existing order items first (if you want to replace all items)
//         existingOrder.getOrderItems().clear();
//         double total = 0;
//         for (var itemReq : request.getOrderItems()) {
//             Product product = productRepo.findById(itemReq.getProductId())
//             .orElseThrow(() -> new RuntimeException("Product not found"));
//             // Optional: check stock? You can add logic if needed
//             OrderItem orderItem = OrderItem.builder()
//             .order(existingOrder)
//             .product(product)
//             .quantity(itemReq.getQuantity())
//             .priceAtPurchase(product.getPrice())
//             .build();
//             existingOrder.getOrderItems().add(orderItem);
//             total += product.getPrice() * itemReq.getQuantity();
//         }
//         existingOrder.setTotalAmount(total);
//         return orderRepo.save(existingOrder);
//     }
// }

package com.examly.springapp.service;
import com.examly.springapp.dto.OrderCreateRequest;
import com.examly.springapp.dto.OrderItemCreateRequest;
import com.examly.springapp.model.Order;
import com.examly.springapp.model.OrderItem;
import com.examly.springapp.model.Product;
import com.examly.springapp.repository.OrderRepository;
import com.examly.springapp.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.*;
@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepo;
    @Autowired
    private ProductRepository productRepo;
    public Order createOrder(OrderCreateRequest request) {
        Order order = Order.builder()
                .customerName(request.getCustomerName())
                .customerEmail(request.getCustomerEmail())
                .shippingAddress(request.getShippingAddress())
                .status("PENDING")
                .orderDate(LocalDateTime.now())
                .orderItems(new ArrayList<>())
                .build();
        double total = 0;
        for (OrderItemCreateRequest itemReq : request.getOrderItems()) {
            Product product = productRepo.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));
            if (product.getStockQuantity() < itemReq.getQuantity()) {
                throw new RuntimeException("Insufficient stock");
            }
            product.setStockQuantity(product.getStockQuantity() - itemReq.getQuantity());
            productRepo.save(product);
            OrderItem orderItem = OrderItem.builder()
                    .order(order)
                    .product(product)
                    .quantity(itemReq.getQuantity())
                    .priceAtPurchase(product.getPrice())
                    .build();
            order.getOrderItems().add(orderItem);
            total += product.getPrice() * itemReq.getQuantity();
        }
        order.setTotalAmount(total);
        return orderRepo.save(order);
    }
    // Updated to return list of Map to avoid serialization issues
    public List<Map<String, Object>> getAllOrders() {
        List<Order> orders = orderRepo.findAll();
        List<Map<String, Object>> result = new ArrayList<>();
        for (Order order : orders) {
            result.add(mapOrderToResponse(order));
        }
        return result;
    }
    // Updated to return Map instead of entity
    public Map<String, Object> getOrderById(Long id) {
        Order order = orderRepo.findById(id)
               .orElseThrow(() -> new RuntimeException("Order not found"));
        return mapOrderToResponse(order);
    }
    public Order updateOrderStatus(Long id, String status) {
        Order order = orderRepo.findById(id)
               .orElseThrow(() -> new RuntimeException("Order not found"));
        if (!List.of("PENDING", "SHIPPED", "DELIVERED", "CANCELLED").contains(status)) {
            throw new IllegalArgumentException("Invalid status");
        }
        order.setStatus(status);
        return orderRepo.save(order);
    }
    public boolean deleteOrder(Long id) {
        if (!orderRepo.existsById(id)) {
            return false;
        }
        orderRepo.deleteById(id);
        return true;
    }
    public Order updateStatus(Long id, String status) {
        return updateOrderStatus(id, status);
    }
    // Implement updateOrder (optional)
    public Map<String, Object> updateOrder(Long id, OrderCreateRequest request) {
        Order existingOrder = orderRepo.findById(id)
               .orElseThrow(() -> new RuntimeException("Order not found"));
        existingOrder.setCustomerName(request.getCustomerName());
        existingOrder.setCustomerEmail(request.getCustomerEmail());
        existingOrder.setShippingAddress(request.getShippingAddress());
        existingOrder.setOrderDate(LocalDateTime.now());
        existingOrder.setStatus("PENDING");
        // Clear existing order items and return stock quantities
        for (OrderItem item : existingOrder.getOrderItems()) {
            Product p = item.getProduct();
            p.setStockQuantity(p.getStockQuantity() + item.getQuantity());
            productRepo.save(p);
        }
        existingOrder.getOrderItems().clear();
        double total = 0;
        for (OrderItemCreateRequest itemReq : request.getOrderItems()) {
            Product product = productRepo.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));
            if (product.getStockQuantity() < itemReq.getQuantity()) {
                throw new RuntimeException("Insufficient stock");
            }
            product.setStockQuantity(product.getStockQuantity() - itemReq.getQuantity());
            productRepo.save(product);
            OrderItem newItem = OrderItem.builder()
                    .order(existingOrder)
                    .product(product)
                   .quantity(itemReq.getQuantity())
                   .priceAtPurchase(product.getPrice())
                    .build();
            existingOrder.getOrderItems().add(newItem);
            total += product.getPrice() * itemReq.getQuantity();
        }
        existingOrder.setTotalAmount(total);
        Order savedOrder = orderRepo.save(existingOrder);
        return mapOrderToResponse(savedOrder);
    }
    // Helper method to map Order entity to Map for response (avoids lazy loading
   // issues)
    private Map<String, Object> mapOrderToResponse(Order order) {
        Map<String, Object> response = new HashMap<>();
        response.put("id", order.getId());
        response.put("customerName", order.getCustomerName());
        response.put("customerEmail", order.getCustomerEmail());
        response.put("shippingAddress", order.getShippingAddress());
        response.put("totalAmount", order.getTotalAmount());
        response.put("status", order.getStatus());
        response.put("orderDate", order.getOrderDate());
        List<Map<String, Object>> orderItemsList = new ArrayList<>();
        for (OrderItem item : order.getOrderItems()) {
            Map<String, Object> itemMap = new HashMap<>();
            itemMap.put("id", item.getId());
            itemMap.put("quantity", item.getQuantity());
            itemMap.put("priceAtPurchase", item.getPriceAtPurchase());
            Map<String, Object> productMap = new HashMap<>();
            productMap.put("id", item.getProduct().getId());
            productMap.put("name", item.getProduct().getName());
            productMap.put("description", item.getProduct().getDescription());
            productMap.put("price", item.getProduct().getPrice());
            productMap.put("category", item.getProduct().getCategory());
            productMap.put("stockQuantity", item.getProduct().getStockQuantity());
            productMap.put("imageUrl", item.getProduct().getImageUrl());
            itemMap.put("product", productMap);
            orderItemsList.add(itemMap);
        }
        response.put("orderItems", orderItemsList);
        return response;
    }
}