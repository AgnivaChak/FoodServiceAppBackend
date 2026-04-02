package com.food.foodservice.repository;
//Update version 2/4
import org.springframework.data.jpa.repository.JpaRepository;
import com.food.foodservice.entity.MenuItem;

import java.util.List;

public interface MenuItemRepository extends JpaRepository<MenuItem, Integer> {

    List<MenuItem> findByRestaurantId(int restaurantId);
    List<MenuItem> findByItemPriceBetween(double minPrice, double maxPrice);
    List<MenuItem> findByItemNameContainingIgnoreCase(String itemName);
}
