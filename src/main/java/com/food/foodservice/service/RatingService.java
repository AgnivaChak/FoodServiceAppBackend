package com.food.foodservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.food.foodservice.entity.Rating;
import com.food.foodservice.repository.RatingRepository;

@Service
public class RatingService {

    @Autowired
    private RatingRepository repo;

    public List<Rating> getAll() {
        return repo.findAll();
    }

    public Rating save(Rating rating) {
        return repo.save(rating);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }

    public List<Rating> getRatingsByCustomerId(int customerId) {
        return repo.findByOrder_Customer_CustomerId(customerId);
    }
    public Rating getById(int id) {
        return repo.findById(id).orElse(null);
    }

    public Rating getByOrderId(int orderId) {
        // You'll need to add this method to RatingRepository
        return repo.findByOrderId(orderId).orElse(null);
    }
}