package com.food.foodservice.controller;
import java.util.Map;
import com.food.foodservice.entity.Order;
import com.food.foodservice.entity.DeliveryDriver;
import com.food.foodservice.service.OrderService;
import com.food.foodservice.service.DeliveryDriverService;
import com.food.foodservice.service.CustomerService;
import com.food.foodservice.service.RestaurantService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RestController
@Validated
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    
    private final OrderService orderService;

    
    private final DeliveryDriverService deliveryDriverService;

    
    private final CustomerService customerService;

    
    private final RestaurantService restaurantService;

    @PostMapping
    public ResponseEntity<?> createOrder(@Valid @RequestBody Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order details cannot be empty");
        }
        
        if (order.getCustomer() == null) {
            throw new IllegalArgumentException("Customer is required for the order");
        }
        
        if (order.getRestaurant() == null) {
            throw new IllegalArgumentException("Restaurant is required for the order");
        }

        
        customerService.getCustomerById(order.getCustomer().getCustomerId());
        restaurantService.getRestaurantById(order.getRestaurant().getRestaurantId());
        
        Order created = orderService.addOrder(order);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(created);
    }


    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getOrderById(@PathVariable @Positive int id) {
        Order order = orderService.getOrderById(id);
        return ResponseEntity.ok(order);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrder(@PathVariable @Positive int id, @Valid @RequestBody Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order details cannot be empty");
        }
        
        if (order.getCustomer() == null) {
            throw new IllegalArgumentException("Customer is required for the order");
        }
        
        if (order.getRestaurant() == null) {
            throw new IllegalArgumentException("Restaurant is required for the order");
        }
        
        if (order.getOrderStatus() == null || order.getOrderStatus().trim().isEmpty()) {
            throw new IllegalArgumentException("Order status is required");
        }

        
        orderService.getOrderById(id);
        customerService.getCustomerById(order.getCustomer().getCustomerId());
        restaurantService.getRestaurantById(order.getRestaurant().getRestaurantId());

        Order updated = orderService.updateOrder(id, order);
        return ResponseEntity.ok(updated);
    }


    @GetMapping("/search/by-status")
    public ResponseEntity<?> getOrdersByStatus(@RequestParam @NotBlank String status) {
        List<Order> orders = orderService.getOrdersByStatus(status);
        if (orders == null || orders.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No orders found with status: " + status);
        }
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/search/by-customer")
    public ResponseEntity<?> getOrdersByCustomer(@RequestParam @Positive int customerId) {
        List<Order> orders = orderService.getOrdersByCustomerId(customerId);
        if (orders == null || orders.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No orders found for customer with id: " + customerId);
        }
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/search/by-restaurant")
    public ResponseEntity<?> getOrdersByRestaurant(@RequestParam @Positive int restaurantId) {
        List<Order> orders = orderService.getOrdersByRestaurantId(restaurantId);
        if (orders == null || orders.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No orders found for restaurant with id: " + restaurantId);
        }
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/search/by-driver")
    public ResponseEntity<?> getOrdersByDriver(@RequestParam @Positive int driverId) {
        List<Order> orders = orderService.getOrdersByDriverId(driverId);
        if (orders == null || orders.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No orders found for driver with id: " + driverId);
        }
        return ResponseEntity.ok(orders);
    }


    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateOrderStatus(@PathVariable @Positive int id, @RequestBody Map<String, String> statusMap) {
        
        Order existing = orderService.getOrderById(id);
        if (existing == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Order not found with id: " + id);
        }
        
        String status = statusMap.get("status");
        if (status == null || status.trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Status cannot be empty");
        }
        
        Order updated = orderService.updateStatus(id, status);
        return ResponseEntity.ok(updated);
    }

        @PutMapping("/{orderId}/assignDriver/{driverId}")
        public ResponseEntity<?> assignDriverToOrder(@PathVariable @Positive int orderId, @PathVariable @Positive int driverId) {
        
        Order order = orderService.getOrderById(orderId);
        if (order == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Order not found with id: " + orderId);
        }
        
        DeliveryDriver driver = deliveryDriverService.getDriverById(driverId);
        if (driver == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Driver not found with id: " + driverId);
        }
        
        Order updated = orderService.assignDriver(orderId, driver);
        return ResponseEntity.ok(updated);
    }
}
