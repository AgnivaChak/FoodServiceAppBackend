package com.food.foodservice.controller;
import java.util.Map;
import com.food.foodservice.entity.Order;
import com.food.foodservice.entity.DeliveryDriver;
import com.food.foodservice.service.OrderService;
import com.food.foodservice.service.DeliveryDriverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private DeliveryDriverService deliveryDriverService;

    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody Order order) {
        if (order == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Order details cannot be empty");
        }
        
        if (order.getCustomer() == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Customer is required for the order");
        }
        
        if (order.getRestaurant() == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Restaurant is required for the order");
        }
        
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
    public ResponseEntity<?> getOrderById(@PathVariable int id) {
        Order order = orderService.getOrderById(id);
        if (order == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Order not found with id: " + id);
        }
        return ResponseEntity.ok(order);
    }


    @PutMapping("/{id}")
    public ResponseEntity<?> updateOrder(@PathVariable int id, @RequestBody Order order) {
        if (order == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Order details cannot be empty");
        }
        
        if (order.getCustomer() == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Customer is required for the order");
        }
        
        if (order.getRestaurant() == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Restaurant is required for the order");
        }
        
        if (order.getOrderStatus() == null || order.getOrderStatus().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Order status is required");
        }
        
        Order updated = orderService.updateOrder(id, order);
        if (updated == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Order not found with id: " + id);
        }
        return ResponseEntity.ok(updated);
    }


    @GetMapping("/search/by-status")
    public ResponseEntity<?> getOrdersByStatus(@RequestParam String status) {
        List<Order> orders = orderService.getOrdersByStatus(status);
        if (orders == null || orders.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No orders found with status: " + status);
        }
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/search/by-customer")
    public ResponseEntity<?> getOrdersByCustomer(@RequestParam int customerId) {
        List<Order> orders = orderService.getOrdersByCustomerId(customerId);
        if (orders == null || orders.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No orders found for customer with id: " + customerId);
        }
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/search/by-restaurant")
    public ResponseEntity<?> getOrdersByRestaurant(@RequestParam int restaurantId) {
        List<Order> orders = orderService.getOrdersByRestaurantId(restaurantId);
        if (orders == null || orders.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No orders found for restaurant with id: " + restaurantId);
        }
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/search/by-driver")
    public ResponseEntity<?> getOrdersByDriver(@RequestParam int driverId) {
        List<Order> orders = orderService.getOrdersByDriverId(driverId);
        if (orders == null || orders.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No orders found for driver with id: " + driverId);
        }
        return ResponseEntity.ok(orders);
    }


    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateOrderStatus(@PathVariable int id, @RequestBody Map<String, String> statusMap) {
        // Check if order exists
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
    public ResponseEntity<?> assignDriverToOrder(
            @PathVariable int orderId, 
            @PathVariable int driverId) {
        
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