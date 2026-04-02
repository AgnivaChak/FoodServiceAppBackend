package com.food.foodservice.repository;
//Update version 2/4
import org.springframework.data.jpa.repository.JpaRepository;
import com.food.foodservice.entity.Rating;

import java.util.List;
import java.util.Optional;

public interface RatingRepository extends JpaRepository<Rating, Integer> {
List<Rating> findByRestaurantId(int restaurantId);

    List<Rating> findByOrder_Customer_CustomerId(int customerId);

    Optional<Rating> findByOrderId(int orderId);
}
