package com.food.foodservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.food.foodservice.entity.MenuItem;
import com.food.foodservice.exception.ResourceNotFoundException;
import com.food.foodservice.repository.MenuItemRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MenuItemService {

    
    private final MenuItemRepository menuItemRepository;

    public List<MenuItem> getAllMenuItems() {
        return menuItemRepository.findAll();
    }

    public MenuItem getMenuItemById(int id) {
        return menuItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("MenuItem", "id", id));
    }

    public List<MenuItem> getMenuItemsByName(String itemName) {
        return menuItemRepository.findByItemNameContainingIgnoreCase(itemName);
    }

    public List<MenuItem> getMenuItemsByPriceRange(double minPrice, double maxPrice) {
        return menuItemRepository.findByItemPriceBetween(minPrice, maxPrice);
    }

    public List<MenuItem> getMenuItemsByRestaurantAndName(int restaurantId, String name) {
        return menuItemRepository.findByRestaurantIdAndItemNameContainingIgnoreCase(restaurantId, name);
    }

    public List<MenuItem> getMenuItemsByRestaurantAndPriceRange(int restaurantId, double minPrice, double maxPrice) {
        return menuItemRepository.findByRestaurantIdAndItemPriceBetween(restaurantId, minPrice, maxPrice);
    }

    
    public List<MenuItem> getMenuItemsByRestaurantId(int restaurantId) {
        return menuItemRepository.findByRestaurantId(restaurantId);
    }

    public MenuItem addMenuItem(MenuItem item) {
        return menuItemRepository.save(item);
    }

    public MenuItem updateMenuItem(int id, MenuItem updatedItem) {
        return menuItemRepository.findById(id).map(item -> {
            item.setItemName(updatedItem.getItemName());
            item.setItemDescription(updatedItem.getItemDescription());
            item.setItemPrice(updatedItem.getItemPrice());
            if (updatedItem.getRestaurantId() > 0) {
                item.setRestaurantId(updatedItem.getRestaurantId());
            }
            return menuItemRepository.save(item);
        }).orElseThrow(() -> new ResourceNotFoundException("MenuItem", "id", id));
    }

    // public void deleteMenuItem(int id) {
    //     menuItemRepository.deleteById(id);
    // }
}