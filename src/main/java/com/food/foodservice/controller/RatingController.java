package com.food.foodservice.controller;

import com.food.foodservice.entity.Rating;
import com.food.foodservice.entity.Order;
import com.food.foodservice.entity.Customer;
import com.food.foodservice.service.RatingService;
import com.food.foodservice.service.OrderService;
import com.food.foodservice.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
public class RatingController {

    @Autowired
    private RatingService ratingService;

    @Autowired
    private OrderService orderService;

    @Autowired
    private CustomerService customerService;

    /**
     * POST /ratings
     * Create a new rating/review for an order
     */
    @PostMapping
    public ResponseEntity<?> createRating(@RequestBody Rating rating) {
        // Validate rating
        if (rating == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Rating details cannot be empty");
        }
        
        // Check if order exists
        Order order = orderService.getOrderById(rating.getOrderId());
        if (order == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Order not found with id: " + rating.getOrderId());
        }
        
        // Check if rating value is valid (1-5)
        if (rating.getRating() < 1 || rating.getRating() > 5) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Rating must be between 1 and 5");
        }
        
        // Check if review text is provided
        if (rating.getReview() == null || rating.getReview().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Review text is required");
        }
        
        // Check if a rating already exists for this order
        // Note: You might need to add this method to RatingRepository
        // For now, we'll just create it
        
        // Set the restaurantId from the order
        rating.setRestaurantId(order.getRestaurant().getRestaurantId());
        
        Rating created = ratingService.save(rating);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(created);
    }

    /**
     * GET /ratings
     * Get all ratings (admin only, but we'll keep it simple)
     */
    @GetMapping
    public ResponseEntity<List<Rating>> getAllRatings() {
        List<Rating> ratings = ratingService.getAll();
        return ResponseEntity.ok(ratings);
    }

    /**
     * GET /ratings/{id}
     * Get a specific rating by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getRatingById(@PathVariable int id) {
        Rating rating = ratingService.getById(id);
        if (rating == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Rating not found with id: " + id);
        }
        return ResponseEntity.ok(rating);
    }

    /**
     * GET /orders/{orderId}/rating
     * Get rating for a specific order
     */
    @GetMapping("/orders/{orderId}/rating")
    public ResponseEntity<?> getRatingByOrderId(@PathVariable int orderId) {
        // Check if order exists
        Order order = orderService.getOrderById(orderId);
        if (order == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Order not found with id: " + orderId);
        }
        
        Rating rating = ratingService.getByOrderId(orderId);
        if (rating == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No rating found for order with id: " + orderId);
        }
        return ResponseEntity.ok(rating);
    }

    /**
     * PUT /ratings/{id}
     * Update a rating
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateRating(@PathVariable int id, @RequestBody Rating rating) {
        // Check if rating exists
        Rating existing = ratingService.getById(id);
        if (existing == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Rating not found with id: " + id);
        }
        
        // Validate update data
        if (rating == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Rating details cannot be empty");
        }
        
        // Validate rating value
        if (rating.getRating() < 1 || rating.getRating() > 5) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Rating must be between 1 and 5");
        }
        
        // Update fields (preserve orderId and restaurantId)
        existing.setRating(rating.getRating());
        existing.setReview(rating.getReview());
        
        Rating updated = ratingService.save(existing);
        return ResponseEntity.ok(updated);
    }

    /**
     * DELETE /ratings/{id}
     * Delete a rating
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRating(@PathVariable int id) {
        Rating existing = ratingService.getById(id);
        if (existing == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Rating not found with id: " + id);
        }
        
        ratingService.delete(id);
        return ResponseEntity.ok("Rating deleted successfully");
    }
}