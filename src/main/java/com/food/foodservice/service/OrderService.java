package com.food.foodservice.service;

import java.util.List;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.food.foodservice.entity.Order;
import com.food.foodservice.exception.ResourceNotFoundException;
import com.food.foodservice.repository.OrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {

    
    private final OrderRepository repository;

    public List<Order> getAllOrders() {
        return repository.findAll();
    }

    public Order getOrderById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
    }

    public List<Order> getOrdersByCustomerId(int customerId) {
        return repository.findByCustomer_CustomerId(customerId);
    }

    public List<Order> getOrdersByRestaurantId(int restaurantId) {
        return repository.findByRestaurant_RestaurantId(restaurantId);
    }

    public List<Order> getOrdersByDriverId(int driverId) {
        return repository.findByDeliveryDriver_DriverId(driverId);
    }

    public List<Order> getOrdersByStatus(String orderStatus) {
        return repository.findByOrderStatus(orderStatus);
    }

    public Order addOrder(Order order) {
        return repository.save(order);
    }

    public Order updateOrder(int id, Order updatedOrder) {
        return repository.findById(id).map(order -> {
            if (updatedOrder.getOrderDate() == null) {
                order.setOrderDate(LocalDateTime.now());
            } else {
                order.setOrderDate(updatedOrder.getOrderDate());
            }
            order.setOrderStatus(updatedOrder.getOrderStatus());
            order.setCustomer(updatedOrder.getCustomer());
            order.setRestaurant(updatedOrder.getRestaurant());
            order.setDeliveryDriver(updatedOrder.getDeliveryDriver());
            return repository.save(order);
        }).orElseThrow(() -> new ResourceNotFoundException("Order", "id", id));
    }

    public Order assignDriver(int orderId, com.food.foodservice.entity.DeliveryDriver driver) {
        return repository.findById(orderId).map(order -> {
            order.setDeliveryDriver(driver);
            return repository.save(order);
        }).orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));
    }

    public Order updateStatus(int orderId, String status) {
        return repository.findById(orderId).map(order -> {
            order.setOrderStatus(status);
            return repository.save(order);
        }).orElseThrow(() -> new ResourceNotFoundException("Order", "id", orderId));
    }

    // public void deleteOrder(int id) {
    //     repository.deleteById(id);
    // }
}
