package com.food.foodservice.controller;

import com.food.foodservice.entity.Customer;
import com.food.foodservice.entity.Order;
import com.food.foodservice.entity.Rating;
import com.food.foodservice.service.CustomerService;
import com.food.foodservice.util.PhoneUtils;
import com.food.foodservice.service.OrderService;
import com.food.foodservice.service.RatingService;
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
@RequestMapping("/customers")
@RequiredArgsConstructor
public class CustomerController {

    
    private final CustomerService customerService;

    
    private final OrderService orderService;

    
    private final RatingService ratingService;

    @PostMapping
    public ResponseEntity<?> createCustomer(@Valid @RequestBody Customer customer) {
        
        if (customer != null) {
            customer.setCustomerPhone(PhoneUtils.normalizePhone(customer.getCustomerPhone()));
        }
        if (customer == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Customer details cannot be empty");
        }
        
        if (customer.getCustomerName() == null || customer.getCustomerName().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Customer name is required");
        }
        
        if (customer.getCustomerEmail() == null || customer.getCustomerEmail().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Customer email is required");
        }
        
        Customer created = customerService.addCustomer(customer);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(created);
    }

    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        List<Customer> customers = customerService.getAllCustomers();
        return ResponseEntity.ok(customers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCustomerById(@PathVariable @Positive int id) {
        Customer customer = customerService.getCustomerById(id);
        if (customer == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Customer not found with id: " + id);
        }
        return ResponseEntity.ok(customer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateCustomer(@PathVariable @Positive int id, @Valid @RequestBody Customer customer) {
     
        if (customer != null) {
            customer.setCustomerPhone(PhoneUtils.normalizePhone(customer.getCustomerPhone()));
        }
        if (customer == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Customer details cannot be empty");
        }
        
        
        if (customer.getCustomerName() == null || customer.getCustomerName().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Customer name is required and cannot be empty");
        }
        
        
        if (customer.getCustomerEmail() == null || customer.getCustomerEmail().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Customer email is required and cannot be empty");
        }
        
        
        if (customer.getCustomerPhone() == null || customer.getCustomerPhone().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Customer phone is required and cannot be empty");
        }
        
        Customer updated = customerService.updateCustomer(id, customer);
        if (updated == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Customer not found with id: " + id);
        }
        return ResponseEntity.ok(updated);
    }



    @GetMapping("/search/by-name")
    public ResponseEntity<?> getCustomersByName(@RequestParam @NotBlank String name) {
        List<Customer> customers = customerService.getCustomersByName(name);
        if (customers == null || customers.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No customers found with name: " + name);
        }
        return ResponseEntity.ok(customers);
    }

    


    @GetMapping("/{id}/orders")
    public ResponseEntity<?> getCustomerOrders(@PathVariable @Positive int id) {
        Customer customer = customerService.getCustomerById(id);
        if (customer == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Customer not found with id: " + id);
        }
        
        List<Order> orders = orderService.getOrdersByCustomerId(id);
        if (orders == null || orders.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No orders found for customer with id: " + id);
        }
        return ResponseEntity.ok(orders);
    }

    @GetMapping("/{id}/reviews")
    public ResponseEntity<?> getCustomerReviews(@PathVariable @Positive int id) {
        Customer customer = customerService.getCustomerById(id);
        if (customer == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Customer not found with id: " + id);
        }
        
        List<Rating> reviews = ratingService.getRatingsByCustomerId(id);
        if (reviews == null || reviews.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No reviews found for customer with id: " + id);
        }
        return ResponseEntity.ok(reviews);
    }
}