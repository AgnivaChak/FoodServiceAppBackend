package com.food.foodservice.controller;

import com.food.foodservice.entity.MenuItem;
import com.food.foodservice.entity.Restaurant;
import com.food.foodservice.service.MenuItemService;
import com.food.foodservice.service.RestaurantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/restaurants/{restaurantId}/menu")
public class MenuItemController {

    @Autowired
    private MenuItemService menuItemService;

    @Autowired
    private RestaurantService restaurantService;


    @GetMapping
    public ResponseEntity<?> getMenuItemsByRestaurant(@PathVariable int restaurantId) {
        Restaurant restaurant = restaurantService.getRestaurantById(restaurantId);
        if (restaurant == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Restaurant not found with id: " + restaurantId);
        }
        
        List<MenuItem> menuItems = menuItemService.getMenuItemsByRestaurantId(restaurantId);
        if (menuItems == null || menuItems.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No menu items found for restaurant with id: " + restaurantId);
        }
        return ResponseEntity.ok(menuItems);
    }


    @PostMapping
    public ResponseEntity<?> addMenuItem(@PathVariable int restaurantId, @RequestBody MenuItem menuItem) {
        Restaurant restaurant = restaurantService.getRestaurantById(restaurantId);
        if (restaurant == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Restaurant not found with id: " + restaurantId);
        }
        
        if (menuItem == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Menu item details cannot be empty");
        }
        
        if (menuItem.getItemName() == null || menuItem.getItemName().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Item name is required");
        }
        
        if (menuItem.getItemPrice() <= 0) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Item price must be greater than 0");
        }
        
        menuItem.setRestaurantId(restaurantId);
        
        MenuItem created = menuItemService.addMenuItem(menuItem);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(created);
    }

    @GetMapping("/{itemId}")
    public ResponseEntity<?> getMenuItemById(@PathVariable int restaurantId, @PathVariable int itemId) {
        Restaurant restaurant = restaurantService.getRestaurantById(restaurantId);
        if (restaurant == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Restaurant not found with id: " + restaurantId);
        }
        
        MenuItem menuItem = menuItemService.getMenuItemById(itemId);
        if (menuItem == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Menu item not found with id: " + itemId);
        }
        
        if (menuItem.getRestaurantId() != restaurantId) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Menu item does not belong to this restaurant");
        }
        
        return ResponseEntity.ok(menuItem);
    }


    @PutMapping("/{itemId}")
    public ResponseEntity<?> updateMenuItem(@PathVariable int restaurantId, 
                                           @PathVariable int itemId, 
                                           @RequestBody MenuItem menuItem) {
        Restaurant restaurant = restaurantService.getRestaurantById(restaurantId);
        if (restaurant == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Restaurant not found with id: " + restaurantId);
        }
        
        MenuItem existing = menuItemService.getMenuItemById(itemId);
        if (existing == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Menu item not found with id: " + itemId);
        }
        
        if (existing.getRestaurantId() != restaurantId) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Menu item does not belong to this restaurant");
        }
        
        if (menuItem == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Menu item details cannot be empty");
        }
        
        menuItem.setRestaurantId(restaurantId);
        
        MenuItem updated = menuItemService.updateMenuItem(itemId, menuItem);
        if (updated == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Menu item not found with id: " + itemId);
        }
        return ResponseEntity.ok(updated);
    }


    @DeleteMapping("/{itemId}")
    public ResponseEntity<?> deleteMenuItem(@PathVariable int restaurantId, @PathVariable int itemId) {
        Restaurant restaurant = restaurantService.getRestaurantById(restaurantId);
        if (restaurant == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Restaurant not found with id: " + restaurantId);
        }
        
        MenuItem existing = menuItemService.getMenuItemById(itemId);
        if (existing == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Menu item not found with id: " + itemId);
        }
        
        if (existing.getRestaurantId() != restaurantId) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Menu item does not belong to this restaurant");
        }
        
        menuItemService.deleteMenuItem(itemId);
        return ResponseEntity.ok("Menu item deleted successfully");
    }
}