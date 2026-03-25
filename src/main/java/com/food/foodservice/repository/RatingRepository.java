package com.food.foodservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.food.foodservice.entity.Rating;

import java.util.List;
import java.util.Optional;

public interface RatingRepository extends JpaRepository<Rating, Integer> {

    List<Rating> findByRestaurant_RestaurantId(int restaurantId);

    List<Rating> findByOrder_Customer_CustomerId(int customerId);
    Optional<Rating> findByOrderId(int orderId);
}