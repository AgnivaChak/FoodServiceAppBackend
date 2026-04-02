package com.food.foodservice.controller;

import com.food.foodservice.entity.DeliveryDriver;
import com.food.foodservice.entity.Order;
import com.food.foodservice.service.DeliveryDriverService;
import com.food.foodservice.service.OrderService;
import com.food.foodservice.util.PhoneUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RestController
@Validated
@RequestMapping("/drivers")
@RequiredArgsConstructor
public class DeliveryDriverController {

    
    private final DeliveryDriverService deliveryDriverService;

    
    private final OrderService orderService;

   
    @PostMapping
    public ResponseEntity<?> createDriver(@Valid @RequestBody DeliveryDriver driver) {
        if (driver != null) {
            driver.setDriverPhone(PhoneUtils.normalizePhone(driver.getDriverPhone()));
        }
        if (driver == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Driver details cannot be empty");
        }
        
        if (driver.getDriverName() == null || driver.getDriverName().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Driver name is required");
        }
        
        if (driver.getDriverPhone() == null || driver.getDriverPhone().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Driver phone is required");
        }
        
        DeliveryDriver created = deliveryDriverService.addDriver(driver);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(created);
    }

    
    @GetMapping
    public ResponseEntity<List<DeliveryDriver>> getAllDrivers() {
        List<DeliveryDriver> drivers = deliveryDriverService.getAllDrivers();
        return ResponseEntity.ok(drivers);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<DeliveryDriver> getDriverById(@PathVariable @Positive int id) {
        DeliveryDriver driver = deliveryDriverService.getDriverById(id);
        return ResponseEntity.ok(driver);
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<DeliveryDriver> updateDriver(@PathVariable @Positive int id, @Valid @RequestBody DeliveryDriver driver) {
        
        deliveryDriverService.getDriverById(id);
        
        if (driver != null) {
            driver.setDriverPhone(PhoneUtils.normalizePhone(driver.getDriverPhone()));
        }
        if (driver == null) {
            throw new IllegalArgumentException("Driver details cannot be empty");
        }
        
        if (driver.getDriverName() == null || driver.getDriverName().trim().isEmpty()) {
            throw new IllegalArgumentException("Driver name is required");
        }
        
        if (driver.getDriverPhone() == null || driver.getDriverPhone().trim().isEmpty()) {
            throw new IllegalArgumentException("Driver phone is required");
        }
        
        if (driver.getDriverVehicle() == null || driver.getDriverVehicle().trim().isEmpty()) {
            throw new IllegalArgumentException("Driver vehicle is required");
        }
        
        DeliveryDriver updated = deliveryDriverService.updateDriver(id, driver);
        return ResponseEntity.ok(updated);
    }

    
    

    @GetMapping("/search/by-name")
    public ResponseEntity<?> getDriversByName(@RequestParam @NotBlank String name) {
        List<DeliveryDriver> drivers = deliveryDriverService.getDriversByName(name);
        if (drivers == null || drivers.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No drivers found with name: " + name);
        }
        return ResponseEntity.ok(drivers);
    }


    @GetMapping("/{id}/orders")
    public ResponseEntity<?> getDriverOrders(@PathVariable @Positive int id) {
        DeliveryDriver driver = deliveryDriverService.getDriverById(id);
        if (driver == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Driver not found with id: " + id);
        }
        
        List<Order> orders = orderService.getOrdersByDriverId(id);
        if (orders == null || orders.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No orders found for driver with id: " + id);
        }
        return ResponseEntity.ok(orders);
    }
}
