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
    public ResponseEntity<?> getMenuItemById(@PathVariable int id) {
        MenuItem item = menuItemService.getMenuItemById(id);

        if (item == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Menu item not found with id: " + id);
        }

        return ResponseEntity.ok(item);
    }

    @GetMapping("/search")
    public ResponseEntity<List<MenuItem>> getMenuItemsByName(@RequestParam String name) {
        return ResponseEntity.ok(menuItemService.getMenuItemsByName(name));
    }

    @GetMapping("/price-range")
    public ResponseEntity<List<MenuItem>> getMenuItemsByPriceRange(
            @RequestParam double min,
            @RequestParam double max) {

        return ResponseEntity.ok(
                menuItemService.getMenuItemsByPriceRange(min, max)
        );
    }

    @GetMapping("/restaurant/{restaurantId}")
    public ResponseEntity<?> getMenuItemsByRestaurant(@PathVariable int restaurantId) {

        if (restaurantService.getRestaurantById(restaurantId) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Restaurant not found with id: " + restaurantId);
        }

        return ResponseEntity.ok(
                menuItemService.getMenuItemsByRestaurantId(restaurantId)
        );
    }

    @PostMapping
    public ResponseEntity<?> addMenuItem(@Valid @RequestBody MenuItem menuItem) {

        if (menuItem == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid menu item data");
        }

        if (restaurantService.getRestaurantById(menuItem.getRestaurantId()) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Restaurant not found");
        }

        MenuItem created = menuItemService.addMenuItem(menuItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateMenuItem(@PathVariable int id, @Valid @RequestBody MenuItem menuItem) {

        MenuItem existing = menuItemService.getMenuItemById(id);

        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Menu item not found with id: " + id);
        }

        menuItem.setRestaurantId(existing.getRestaurantId());

        MenuItem updated = menuItemService.updateMenuItem(id, menuItem);
        return ResponseEntity.ok(updated);
    }
}