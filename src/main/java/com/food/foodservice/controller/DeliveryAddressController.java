package com.food.foodservice.controller;

import com.food.foodservice.entity.DeliveryAddress;
import com.food.foodservice.entity.Customer;
import com.food.foodservice.service.DeliveryAddressService;
import com.food.foodservice.service.CustomerService;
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
@RequiredArgsConstructor
public class DeliveryAddressController {

   
    private final DeliveryAddressService deliveryAddressService;

    
    private final CustomerService customerService;

    
    @PostMapping("/customers/{customerId}/addresses")
    public ResponseEntity<?> addAddress(@PathVariable @Positive int customerId, @Valid @RequestBody DeliveryAddress address) {
        
        Customer customer = customerService.getCustomerById(customerId);
        if (customer == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Customer not found with id: " + customerId);
        }
       
        if (address == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Address details cannot be empty");
        }
        
        if (address.getAddressLine1() == null || address.getAddressLine1().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Address line 1 is required");
        }
        
        if (address.getCity() == null || address.getCity().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("City is required");
        }
        
        if (address.getPostalCode() == null || address.getPostalCode().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Postal code is required");
        }
        
        
        address.setCustomer(customer);
        
        DeliveryAddress created = deliveryAddressService.save(address);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(created);
    }

    
    @GetMapping("/customers/{customerId}/addresses")
    public ResponseEntity<?> getAddressesByCustomer(@PathVariable @Positive int customerId) {
        
        Customer customer = customerService.getCustomerById(customerId);
        if (customer == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Customer not found with id: " + customerId);
        }
        
        List<DeliveryAddress> addresses = deliveryAddressService.getByCustomerId(customerId);
        if (addresses == null || addresses.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No addresses found for customer with id: " + customerId);
        }
        return ResponseEntity.ok(addresses);
    }

    
    @GetMapping("/addresses/{id}")
    public ResponseEntity<?> getAddressById(@PathVariable @Positive int id) {
        DeliveryAddress address = deliveryAddressService.getById(id);
        if (address == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Address not found with id: " + id);
        }
        return ResponseEntity.ok(address);
    }

   
    @PutMapping("/addresses/{id}")
    public ResponseEntity<?> updateAddress(@PathVariable @Positive int id, @Valid @RequestBody DeliveryAddress address) {
        
        DeliveryAddress existing = deliveryAddressService.getById(id);
        if (existing == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Address not found with id: " + id);
        }
        
        
        if (address == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Address details cannot be empty");
        }
        
        
        if (address.getAddressLine1() == null || address.getAddressLine1().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Address line 1 is required and cannot be empty");
        }
        
       
        if (address.getCity() == null || address.getCity().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("City is required and cannot be empty");
        }
        
        
        if (address.getPostalCode() == null || address.getPostalCode().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Postal code is required and cannot be empty");
        }
        
        
        existing.setAddressLine1(address.getAddressLine1());
        existing.setAddressLine2(address.getAddressLine2());
        existing.setCity(address.getCity());
        existing.setState(address.getState());
        existing.setPostalCode(address.getPostalCode());
        
        DeliveryAddress updated = deliveryAddressService.save(existing);
        return ResponseEntity.ok(updated);
    }

    

    @GetMapping("/addresses/search/by-city")
    public ResponseEntity<?> getAddressesByCity(@RequestParam @NotBlank String city) {
        List<DeliveryAddress> addresses = deliveryAddressService.getByCity(city);
        if (addresses == null || addresses.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No addresses found in city: " + city);
        }
        return ResponseEntity.ok(addresses);
    }

    @GetMapping("/addresses/search/by-state")
    public ResponseEntity<?> getAddressesByState(@RequestParam @NotBlank String state) {
        List<DeliveryAddress> addresses = deliveryAddressService.getByState(state);
        if (addresses == null || addresses.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No addresses found in state: " + state);
        }
        return ResponseEntity.ok(addresses);
    }
}
