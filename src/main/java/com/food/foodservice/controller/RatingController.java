package com.food.foodservice.controller;
//update version 2/4
import com.food.foodservice.entity.Rating;
import com.food.foodservice.exception.ResourceNotFoundException;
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

        Order order = orderService.getOrderById(rating.getOrderId());

        restaurantService.getRestaurantById(rating.getRestaurantId());

        if (order.getRestaurant() == null) {
            throw new ResourceNotFoundException("Order is not linked to any restaurant");
        }

        int orderRestaurantId = order.getRestaurant().getRestaurantId();
   
        if (rating.getRestaurantId() != orderRestaurantId) {
            throw new IllegalArgumentException(
                "Restaurant ID does not match the restaurant of the given order"
            );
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
        orderService.getOrderById(orderId);  
        Rating rating = ratingService.getByOrderId(orderId);
        return ResponseEntity.ok(rating);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Rating> updateRating(@PathVariable @Positive int id, @Valid @RequestBody Rating rating) {
        Order order = orderService.getOrderById(rating.getOrderId());

        restaurantService.getRestaurantById(rating.getRestaurantId());

        if (order.getRestaurant() == null) {
            throw new ResourceNotFoundException("Order is not linked to any restaurant");
        }

        int orderRestaurantId = order.getRestaurant().getRestaurantId();
   
        if (rating.getRestaurantId() != orderRestaurantId) {
            throw new IllegalArgumentException(
                "Restaurant ID does not match the restaurant of the given order"
            );
        }
        Rating updated = ratingService.updateRating(id, rating);
        return ResponseEntity.ok(updated);
    }


    @GetMapping("/search/by-restaurant")
    public ResponseEntity<List<Rating>> getRatingsByRestaurant(@RequestParam @Positive int restaurantId) {
        List<Rating> ratings = ratingService.getRatingsByRestaurantId(restaurantId);
        if (ratings.isEmpty()) {
            throw new ResourceNotFoundException("No ratings found for restaurant with id: " + restaurantId);    
        }
        return ResponseEntity.ok(ratings);
    }

    @GetMapping("/search/by-customer")
    public ResponseEntity<List<Rating>> getRatingsByCustomer(@RequestParam @Positive int customerId) {
        List<Rating> ratings = ratingService.getRatingsByCustomerId(customerId);
        if (ratings.isEmpty()) {
            throw new ResourceNotFoundException("No ratings found for customer with id: " + customerId);
        }
        return ResponseEntity.ok(ratings);
    }
}
