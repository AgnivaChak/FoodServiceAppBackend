package com.food.foodservice.controller;

import com.food.foodservice.entity.Restaurant;
import com.food.foodservice.entity.Rating;
import com.food.foodservice.entity.DeliveryAddress;
import com.food.foodservice.service.RestaurantService;
import com.food.foodservice.util.PhoneUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    @PostMapping
    public ResponseEntity<?> createRestaurant(@RequestBody Restaurant restaurant) {
        if (restaurant != null) {
            restaurant.setRestaurantPhone(PhoneUtils.normalizeForStorage(restaurant.getRestaurantPhone()));
        }
        if (restaurant == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Restaurant details cannot be empty");
        }
        
        if (restaurant.getRestaurantName() == null || restaurant.getRestaurantName().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Restaurant name is required");
        }
        
        Restaurant created = restaurantService.addRestaurant(restaurant);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(created);
    }

    @GetMapping
    public ResponseEntity<List<Restaurant>> getAllRestaurants() {
        List<Restaurant> restaurants = restaurantService.getAllRestaurants();
        return ResponseEntity.ok(restaurants);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRestaurantById(@PathVariable int id) {
        Restaurant restaurant = restaurantService.getRestaurantById(id);
        if (restaurant == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Restaurant not found with id: " + id);
        }
        return ResponseEntity.ok(restaurant);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateRestaurant(@PathVariable int id, @RequestBody Restaurant restaurant) {
        if (restaurant != null) {
            restaurant.setRestaurantPhone(PhoneUtils.normalizeForStorage(restaurant.getRestaurantPhone()));
        }
        if (restaurant == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Restaurant details cannot be empty");
        }
        
        if (restaurant.getRestaurantName() == null || restaurant.getRestaurantName().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Restaurant name is required");
        }
        
        Restaurant updated = restaurantService.updateRestaurant(id, restaurant);
        if (updated == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Restaurant not found with id: " + id);
        }
        return ResponseEntity.ok(updated);
    }

    

    @GetMapping("/search/by-name")
    public ResponseEntity<?> getRestaurantsByName(@RequestParam String name) {
        List<Restaurant> restaurants = restaurantService.getRestaurantsByName(name);
        if (restaurants == null || restaurants.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No restaurants found with name: " + name);
        }
        return ResponseEntity.ok(restaurants);
    }


    @GetMapping("/{id}/reviews")
    public ResponseEntity<?> getRestaurantReviews(@PathVariable int id) {
        Restaurant restaurant = restaurantService.getRestaurantById(id);
        if (restaurant == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Restaurant not found with id: " + id);
        }
        
        List<Rating> reviews = restaurantService.getReviewsByRestaurant(id);
        if (reviews == null || reviews.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No reviews found for restaurant with id: " + id);
        }
        return ResponseEntity.ok(reviews);
    }

    @GetMapping("/{id}/delivery-areas")
    public ResponseEntity<?> getDeliveryAreas(@PathVariable int id) {
        Restaurant restaurant = restaurantService.getRestaurantById(id);
        if (restaurant == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Restaurant not found with id: " + id);
        }
        
        List<DeliveryAddress> deliveryAreas = restaurantService.getDeliveryAreasByRestaurant(id);
        if (deliveryAreas == null || deliveryAreas.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No delivery areas found for restaurant with id: " + id);
        }
        return ResponseEntity.ok(deliveryAreas);
    }
}