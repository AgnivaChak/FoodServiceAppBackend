package com.food.foodservice.service;
//Update version 2/4
import java.util.List;

import org.springframework.stereotype.Service;

import com.food.foodservice.entity.Rating;
import com.food.foodservice.exception.ResourceNotFoundException;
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
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Rating", "id", id));
    }           

    public Rating getByOrderId(int orderId) {
        return repo.findByOrderId(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Rating", "orderId", orderId));
    }

    public List<Rating> getRatingsByRestaurantId(int restaurantId) {
        return repo.findByRestaurantId(restaurantId); 
    }

    public List<Rating> getRatingsByCustomerId(int customerId) {
        return repo.findByOrder_Customer_CustomerId(customerId);
    }

    public Rating save(Rating rating) {
        if (repo.findByOrderId(rating.getOrderId()).isPresent()) {
            throw new IllegalArgumentException("A rating already exists for order id: " + rating.getOrderId());
        }
        return repo.save(rating);
    }

    public Rating updateRating(int id, Rating updatedRating) {
        return repo.findById(id).map(rating -> {
            rating.setOrderId(updatedRating.getOrderId());
            rating.setRestaurantId(updatedRating.getRestaurantId());
            rating.setRating(updatedRating.getRating());
            rating.setReview(updatedRating.getReview());
            return repo.save(rating);
        }).orElseThrow(() -> new ResourceNotFoundException("Rating", "id", id));
    }

    // public void delete(int id) {
    //     repo.deleteById(id);
    // }
}
