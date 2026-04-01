package com.food.foodservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.food.foodservice.entity.MenuItem;

import java.util.List;

public interface MenuItemRepository extends JpaRepository<MenuItem, Integer> {

    List<MenuItem> findByRestaurantId(int restaurantId);
    List<MenuItem> findByItemName(String itemName);
    List<MenuItem> findByItemPriceBetween(double minPrice, double maxPrice);
    List<MenuItem> findByRestaurantIdAndItemNameContainingIgnoreCase(int restaurantId, String itemName);
    List<MenuItem> findByRestaurantIdAndItemPriceBetween(int restaurantId, double minPrice, double maxPrice);
    List<MenuItem> findByItemNameContainingIgnoreCase(String itemName);
}