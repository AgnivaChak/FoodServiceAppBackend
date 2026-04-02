package com.food.foodservice.controller;
//update version 2/4
import com.food.foodservice.entity.MenuItem;
import com.food.foodservice.exception.ResourceNotFoundException;
import com.food.foodservice.service.MenuItemService;
import com.food.foodservice.service.RestaurantService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menu-items")
@Validated
@RequiredArgsConstructor
public class MenuItemController {

    
    private final MenuItemService menuItemService;

    
    private final RestaurantService restaurantService;

    @GetMapping
    public ResponseEntity<List<MenuItem>> getAllMenuItems() {
        return ResponseEntity.ok(menuItemService.getAllMenuItems());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getMenuItemById(@PathVariable @Positive int id) {
        MenuItem item = menuItemService.getMenuItemById(id);
        return ResponseEntity.ok(item);
    }

    @GetMapping("/search")
    public ResponseEntity<List<MenuItem>> getMenuItemsByName(@RequestParam @NotBlank String name) {
        List<MenuItem> items = menuItemService.getMenuItemsByName(name);
        if (items.isEmpty()) {
            throw new ResourceNotFoundException("No menu items found with name: " + name);
        }
        return ResponseEntity.ok(items);
    }

    @GetMapping("/price-range")
    public ResponseEntity<List<MenuItem>> getMenuItemsByPriceRange(
            @RequestParam @PositiveOrZero double min,
            @RequestParam @PositiveOrZero double max) {
                if (min > max) {
            throw new IllegalArgumentException("min cannot be greater than max");
                                }
        List<MenuItem> items = menuItemService.getMenuItemsByPriceRange(min, max);
        if (items.isEmpty()) {
            throw new ResourceNotFoundException("No menu items found in price range: " + min + " - " + max);
        }
        return ResponseEntity.ok(items);
    }

    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<MenuItem>> getMenuItemsByRestaurant(@PathVariable @Positive int restaurantId) {
        
        List<MenuItem> items = menuItemService.getMenuItemsByRestaurantId(restaurantId);
         restaurantService.getRestaurantById(restaurantId); 
        if (items.isEmpty()) {
            throw new ResourceNotFoundException("No menu items found for restaurant: " + restaurantId);
        }
        
        return ResponseEntity.ok(items);
    }

    @PostMapping
    public ResponseEntity<MenuItem> addMenuItem(@Valid @RequestBody MenuItem menuItem) {

        restaurantService.getRestaurantById(menuItem.getRestaurantId());

        MenuItem created = menuItemService.addMenuItem(menuItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MenuItem> updateMenuItem(@PathVariable @Positive int id, @Valid @RequestBody MenuItem menuItem) {
         restaurantService.getRestaurantById(menuItem.getRestaurantId()); 
        
        MenuItem updated = menuItemService.updateMenuItem(id, menuItem);
        return ResponseEntity.ok(updated);
    }
}
