package com.food.foodservice.controller;

import com.food.foodservice.entity.Rating;
import com.food.foodservice.entity.Order;

import com.food.foodservice.service.RatingService;
import com.food.foodservice.service.OrderService;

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


    @PostMapping
    public ResponseEntity<?> createRating(@Valid @RequestBody Rating rating) {
        if (rating == null) {
            throw new IllegalArgumentException("Rating details cannot be empty");
        }
        
        Order order = orderService.getOrderById(rating.getOrderId());
        if (order == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Order not found with id: " + rating.getOrderId());
        }
        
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
    public ResponseEntity<?> getRatingById(@PathVariable @Positive int id) {
        Rating rating = ratingService.getById(id);
        return ResponseEntity.ok(rating);
    }


    @GetMapping("/orders/{orderId}/rating")
    public ResponseEntity<?> getRatingByOrderId(@PathVariable @Positive int orderId) {
        Order order = orderService.getOrderById(orderId);
        if (order == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Order not found with id: " + orderId);
        }
        
        Rating rating = ratingService.getByOrderId(orderId);
        return ResponseEntity.ok(rating);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRating(@PathVariable @Positive int id, @Valid @RequestBody Rating rating) {
        Rating existing = ratingService.getById(id);
        
        if (rating == null) {
            throw new IllegalArgumentException("Rating details cannot be empty");
        }
        
        if (rating.getRating() < 1 || rating.getRating() > 5) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Rating must be between 1 and 5");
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