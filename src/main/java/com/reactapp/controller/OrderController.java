package com.reactapp.controller;

import com.reactapp.dto.CheckoutRequest;
import com.reactapp.model.Order;
import com.reactapp.model.OrderItem;
import com.reactapp.model.Product;
import com.reactapp.repository.OrderRepository;
import com.reactapp.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class OrderController {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderController(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    @PostMapping("/checkout")
    public ResponseEntity<?> checkout(@RequestBody CheckoutRequest request) {
        try {
            // Calculate total
            double total = 0;
            for (CheckoutRequest.CartItem item : request.getCartItems()) {
                total += item.getPrice() * item.getQuantity();
            }

            // Create order
            Order order = new Order(
                request.getCustomerName(),
                request.getCustomerEmail(),
                request.getCustomerPhone(),
                request.getShippingAddress(),
                request.getCity(),
                request.getState(),
                request.getPincode(),
                total
            );

            // Add order items
            for (CheckoutRequest.CartItem cartItem : request.getCartItems()) {
                Product product = productRepository.findById(cartItem.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));
                
                OrderItem orderItem = new OrderItem(product, cartItem.getQuantity(), cartItem.getPrice());
                order.addOrderItem(orderItem);
            }

            // Save order
            Order savedOrder = orderRepository.save(order);

            // Return response
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("orderId", savedOrder.getId());
            response.put("message", "Order placed successfully!");
            response.put("orderDate", savedOrder.getOrderDate());
            response.put("totalAmount", savedOrder.getTotalAmount());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "Failed to process order: " + e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return orderRepository.findAllByOrderByOrderDateDesc();
    }

    @GetMapping("/orders/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable Long id) {
        return orderRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/orders/customer/{email}")
    public List<Order> getOrdersByCustomerEmail(@PathVariable String email) {
        return orderRepository.findByCustomerEmailOrderByOrderDateDesc(email);
    }
}