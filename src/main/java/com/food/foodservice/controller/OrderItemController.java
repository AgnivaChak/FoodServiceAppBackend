package com.food.foodservice.controller;

import com.food.foodservice.entity.OrderItem;
import com.food.foodservice.entity.Order;

import com.food.foodservice.service.OrderItemService;
import com.food.foodservice.service.OrderService;
import com.food.foodservice.service.MenuItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RestController
@Validated
@RequiredArgsConstructor
public class OrderItemController {

    
    private final OrderItemService orderItemService;

   
    private final OrderService orderService;

    
    private final MenuItemService menuItemService;

    @PostMapping("/orders/{orderId}/items")
    public ResponseEntity<OrderItem> addOrderItem(@PathVariable @Positive int orderId, @Valid @RequestBody OrderItem orderItem) {
        Order order = orderService.getOrderById(orderId);
        
        if (orderItem == null) {
            throw new IllegalArgumentException("Order item details cannot be empty");
        }

        if (orderItem.getMenuItem() == null || orderItem.getMenuItem().getItemId() <= 0) {
            throw new IllegalArgumentException("Valid item_id is required");
        }

        menuItemService.getMenuItemById(orderItem.getMenuItem().getItemId());
        
        if (orderItem.getQuantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        
        orderItem.setOrder(order);
        OrderItem created = orderItemService.save(orderItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/orders/{orderId}/items")
    public ResponseEntity<List<OrderItem>> getOrderItems(@PathVariable @Positive int orderId) {
        orderService.getOrderById(orderId);
        List<OrderItem> items = orderItemService.getByOrderId(orderId);
        return ResponseEntity.ok(items);
    }


    @GetMapping("/order-items/{id}")
    public ResponseEntity<OrderItem> getOrderItemById(@PathVariable @Positive int id) {
        OrderItem orderItem = orderItemService.getById(id);
        return ResponseEntity.ok(orderItem);
    }


    @PutMapping("/order-items/{id}")
    public ResponseEntity<OrderItem> updateOrderItem(@PathVariable @Positive int id, @Valid @RequestBody OrderItem orderItem) {
       
        OrderItem existing = orderItemService.getById(id);
        
        if (orderItem == null) {
            throw new IllegalArgumentException("Order item details cannot be empty");
        }
        
        if (orderItem.getQuantity() <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0");
        }
        
        if (orderItem.getOrder() == null || orderItem.getOrder().getOrderId() <= 0) {
            throw new IllegalArgumentException("Valid order_id is required");
        }
        
        if (orderItem.getMenuItem() == null || orderItem.getMenuItem().getItemId() <= 0) {
            throw new IllegalArgumentException("Valid item_id is required");
        }
        
       
        orderService.getOrderById(orderItem.getOrder().getOrderId());
        menuItemService.getMenuItemById(orderItem.getMenuItem().getItemId());
        
        existing.setOrder(orderItem.getOrder());
        existing.setMenuItem(orderItem.getMenuItem());
        existing.setQuantity(orderItem.getQuantity());
        
        OrderItem updated = orderItemService.save(existing);
        return ResponseEntity.ok(updated);
    }

    

    @GetMapping("/order-items/search/by-item")
    public ResponseEntity<?> getOrderItemsByItem(@RequestParam @Positive int itemId) {
        List<OrderItem> items = orderItemService.getByItemId(itemId);
        if (items == null || items.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No order items found for item with id: " + itemId);
        }
        return ResponseEntity.ok(items);
    }
}
