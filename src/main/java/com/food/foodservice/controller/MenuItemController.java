package com.food.foodservice.controller;

import com.food.foodservice.entity.MenuItem;

import com.food.foodservice.service.MenuItemService;
import com.food.foodservice.service.RestaurantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/menu-items")
@RequiredArgsConstructor
public class MenuItemController {

    
    private final MenuItemService menuItemService;

    
    private final RestaurantService restaurantService;

    @GetMapping
    public ResponseEntity<List<MenuItem>> getAllMenuItems() {
        return ResponseEntity.ok(menuItemService.getAllMenuItems());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getMenuItemById(@PathVariable int id) {
        MenuItem item = menuItemService.getMenuItemById(id);
        return ResponseEntity.ok(item);
    }

    @GetMapping("/search")
    public ResponseEntity<List<MenuItem>> getMenuItemsByName(@RequestParam String name) {
        List<MenuItem> items = menuItemService.getMenuItemsByName(name);
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("No menu items found with name: " + name);
        }
        return ResponseEntity.ok(items);
    }

    @GetMapping("/price-range")
    public ResponseEntity<List<MenuItem>> getMenuItemsByPriceRange(
            @RequestParam double min,
            @RequestParam double max) {
        List<MenuItem> items = menuItemService.getMenuItemsByPriceRange(min, max);
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("No menu items found in price range: " + min + " - " + max);
        }
        return ResponseEntity.ok(items);
    }

    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<List<MenuItem>> getMenuItemsByRestaurant(@PathVariable int restaurantId) {
        restaurantService.getRestaurantById(restaurantId);  // Validates restaurant exists
        return ResponseEntity.ok(
                menuItemService.getMenuItemsByRestaurantId(restaurantId)
        );
    }

    @PostMapping
    public ResponseEntity<MenuItem> addMenuItem(@Valid @RequestBody MenuItem menuItem) {
        if (menuItem == null) {
            throw new IllegalArgumentException("Invalid menu item data");
        }

        restaurantService.getRestaurantById(menuItem.getRestaurantId());  // Validates restaurant exists

        MenuItem created = menuItemService.addMenuItem(menuItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MenuItem> updateMenuItem(@PathVariable int id, @Valid @RequestBody MenuItem menuItem) {
        MenuItem existing = menuItemService.getMenuItemById(id);
        
        
        if (menuItem.getRestaurantId() > 0 && menuItem.getRestaurantId() != existing.getRestaurantId()) {
            restaurantService.getRestaurantById(menuItem.getRestaurantId());  // Throws 404 if not found
        } else {
            
            menuItem.setRestaurantId(existing.getRestaurantId());
        }
        
        MenuItem updated = menuItemService.updateMenuItem(id, menuItem);
        return ResponseEntity.ok(updated);
    }
}