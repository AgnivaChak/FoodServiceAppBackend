package com.food.foodservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.food.foodservice.entity.Restaurant;
import java.util.List;

public interface RestaurantRepository extends JpaRepository<Restaurant, Integer> {
    List<Restaurant> findByRestaurantName(String restaurantName);
    List<Restaurant> findByRestaurantPhone(String restaurantPhone);
    List<Restaurant> findByRestaurantPhoneContaining(String restaurantPhone);
}