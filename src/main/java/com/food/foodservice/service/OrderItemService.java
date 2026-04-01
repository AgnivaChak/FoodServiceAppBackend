package com.food.foodservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.food.foodservice.entity.OrderItem;
import com.food.foodservice.exception.ResourceNotFoundException;
import com.food.foodservice.repository.OrderItemRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderItemService {

    
    private final OrderItemRepository repository;

    public List<OrderItem> getAll() {
        return repository.findAll();
    }

    public OrderItem getById(int id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("OrderItem", "id", id));
    }

    public List<OrderItem> getByOrderId(int orderId) {
        return repository.findByOrder_OrderId(orderId);
    }

    public List<OrderItem> getByItemId(int itemId) {
        return repository.findByMenuItem_ItemId(itemId);
    }

    public OrderItem save(OrderItem item) {
        return repository.save(item);
    }

    public OrderItem updateOrderItem(int id, OrderItem updatedItem) {
        return repository.findById(id).map(item -> {
            item.setOrder(updatedItem.getOrder());
            item.setMenuItem(updatedItem.getMenuItem());
            item.setQuantity(updatedItem.getQuantity());
            return repository.save(item);
        }).orElseThrow(() -> new ResourceNotFoundException("OrderItem", "id", id));
    }

}
