package com.food.foodservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.food.foodservice.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Integer> {
}