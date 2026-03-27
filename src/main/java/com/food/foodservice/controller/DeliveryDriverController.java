package com.food.foodservice.controller;

import com.food.foodservice.entity.DeliveryDriver;
import com.food.foodservice.entity.Order;
import com.food.foodservice.service.DeliveryDriverService;
import com.food.foodservice.service.OrderService;
import com.food.foodservice.util.PhoneUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/drivers")
public class DeliveryDriverController {

    @Autowired
    private DeliveryDriverService deliveryDriverService;

    @Autowired
    private OrderService orderService;

   
    @PostMapping
    public ResponseEntity<?> createDriver(@RequestBody DeliveryDriver driver) {
        if (driver != null) {
            driver.setDriverPhone(PhoneUtils.normalizeForStorage(driver.getDriverPhone()));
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
    public ResponseEntity<?> getDriverById(@PathVariable int id) {
        DeliveryDriver driver = deliveryDriverService.getDriverById(id);
        if (driver == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Driver not found with id: " + id);
        }
        return ResponseEntity.ok(driver);
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateDriver(@PathVariable int id, @RequestBody DeliveryDriver driver) {
        if (driver != null) {
            driver.setDriverPhone(PhoneUtils.normalizeForStorage(driver.getDriverPhone()));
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
        
        if (driver.getDriverVehicle() == null || driver.getDriverVehicle().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Driver vehicle is required");
        }
        
        DeliveryDriver updated = deliveryDriverService.updateDriver(id, driver);
        if (updated == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Driver not found with id: " + id);
        }
        return ResponseEntity.ok(updated);
    }

    
    

    @GetMapping("/search/by-name")
    public ResponseEntity<?> getDriversByName(@RequestParam String name) {
        List<DeliveryDriver> drivers = deliveryDriverService.getDriversByName(name);
        if (drivers == null || drivers.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No drivers found with name: " + name);
        }
        return ResponseEntity.ok(drivers);
    }


    @GetMapping("/{id}/orders")
    public ResponseEntity<?> getDriverOrders(@PathVariable int id) {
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