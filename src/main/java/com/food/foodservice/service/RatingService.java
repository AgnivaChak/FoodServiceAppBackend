package com.food.foodservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.food.foodservice.entity.Rating;
import com.food.foodservice.repository.RatingRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RatingService {

    
    private final RatingRepository repo;

    public List<Rating> getAll() {
        return repo.findAll();
    }

    public Rating getById(int id) {
        return repo.findById(id).orElse(null);
    }

    public Rating getByOrderId(int orderId) {
        return repo.findByOrderId(orderId).orElse(null);
    }

    public List<Rating> getRatingsByRestaurantId(int restaurantId) {
        return repo.findByRestaurant_RestaurantId(restaurantId);
    }

    public List<Rating> getRatingsByCustomerId(int customerId) {
        return repo.findByOrder_Customer_CustomerId(customerId);
    }

    public Rating save(Rating rating) {
        return repo.save(rating);
    }

    public Rating updateRating(int id, Rating updatedRating) {
        return repo.findById(id).map(rating -> {
            rating.setOrderId(updatedRating.getOrderId());
            rating.setRestaurantId(updatedRating.getRestaurantId());
            rating.setRating(updatedRating.getRating());
            rating.setReview(updatedRating.getReview());
            return repo.save(rating);
        }).orElse(null);
    }

    // public void delete(int id) {
    //     repo.deleteById(id);
    // }
}