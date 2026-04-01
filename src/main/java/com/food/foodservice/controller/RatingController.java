package com.food.foodservice.controller;

import com.food.foodservice.entity.Rating;
import com.food.foodservice.entity.Order;

import com.food.foodservice.service.RatingService;
import com.food.foodservice.service.OrderService;
import com.food.foodservice.service.RestaurantService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RestController
@Validated
@RequestMapping("/ratings")
@RequiredArgsConstructor
public class RatingController {

    
    private final RatingService ratingService;

    
    private final OrderService orderService;

    
    private final RestaurantService restaurantService;


    @PostMapping
    public ResponseEntity<Rating> createRating(@Valid @RequestBody Rating rating) {
        if (rating == null) {
            throw new IllegalArgumentException("Rating details cannot be empty");
        }
        
        
        Order order = orderService.getOrderById(rating.getOrderId());
        
        if (rating.getRating() < 1 || rating.getRating() > 5) {
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }
        
        if (rating.getReview() == null || rating.getReview().trim().isEmpty()) {
            throw new IllegalArgumentException("Review text is required");
        }
        
        
        if (rating.getRestaurantId() > 0) {
            restaurantService.getRestaurantById(rating.getRestaurantId());  
        } else {
            
            if (order.getRestaurant() != null) {
                rating.setRestaurantId(order.getRestaurant().getRestaurantId());
            } else {
                throw new IllegalArgumentException("Restaurant ID is required");
            }
        }
        
        Rating created = ratingService.save(rating);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }


    @GetMapping
    public ResponseEntity<List<Rating>> getAllRatings() {
        List<Rating> ratings = ratingService.getAll();
        return ResponseEntity.ok(ratings);
    }


    @GetMapping("/{id}")
    public ResponseEntity<Rating> getRatingById(@PathVariable @Positive int id) {
        Rating rating = ratingService.getById(id);
        return ResponseEntity.ok(rating);
    }


    @GetMapping("/orders/{orderId}/rating")
    public ResponseEntity<Rating> getRatingByOrderId(@PathVariable @Positive int orderId) {
        orderService.getOrderById(orderId);  // Validates order exists
        Rating rating = ratingService.getByOrderId(orderId);
        return ResponseEntity.ok(rating);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Rating> updateRating(@PathVariable @Positive int id, @Valid @RequestBody Rating rating) {
        Rating existing = ratingService.getById(id);
        
        if (rating == null) {
            throw new IllegalArgumentException("Rating details cannot be empty");
        }
        

        
        if (rating.getOrderId() > 0) {
            orderService.getOrderById(rating.getOrderId()); 
        }
        
        if (rating.getRestaurantId() > 0) {
            restaurantService.getRestaurantById(rating.getRestaurantId());  
        }
        
        existing.setRating(rating.getRating());
        existing.setReview(rating.getReview());
        if (rating.getOrderId() > 0) {
            existing.setOrderId(rating.getOrderId());
        }
        if (rating.getRestaurantId() > 0) {
            existing.setRestaurantId(rating.getRestaurantId());
        }
        
        existing.setRating(rating.getRating());
        existing.setReview(rating.getReview());
        
        Rating updated = ratingService.save(existing);
        return ResponseEntity.ok(updated);
    }


    @GetMapping("/search/by-restaurant")
    public ResponseEntity<?> getRatingsByRestaurant(@RequestParam @Positive int restaurantId) {
        List<Rating> ratings = ratingService.getRatingsByRestaurantId(restaurantId);
        if (ratings == null || ratings.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No ratings found for restaurant with id: " + restaurantId);
        }
        return ResponseEntity.ok(ratings);
    }

    @GetMapping("/search/by-customer")
    public ResponseEntity<?> getRatingsByCustomer(@RequestParam @Positive int customerId) {
        List<Rating> ratings = ratingService.getRatingsByCustomerId(customerId);
        if (ratings == null || ratings.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No ratings found for customer with id: " + customerId);
        }
        return ResponseEntity.ok(ratings);
    }
}