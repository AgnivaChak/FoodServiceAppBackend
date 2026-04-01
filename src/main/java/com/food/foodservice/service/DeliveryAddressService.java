package com.food.foodservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.food.foodservice.entity.DeliveryAddress;
import com.food.foodservice.exception.ResourceNotFoundException;
import com.food.foodservice.repository.DeliveryAddressRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DeliveryAddressService {

    
    private final DeliveryAddressRepository repo;

    public List<DeliveryAddress> getAll() {
        return repo.findAll();
    }

    public DeliveryAddress getById(int id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("DeliveryAddress", "id", id));
    }

    public List<DeliveryAddress> getByCustomerId(int customerId) {
        return repo.findByCustomer_CustomerId(customerId);
    }

    public List<DeliveryAddress> getByCity(String city) {
        return repo.findByCity(city);
    }

    public List<DeliveryAddress> getByState(String state) {
        return repo.findByState(state);
    }

    public DeliveryAddress save(DeliveryAddress address) {
        return repo.save(address);
    }

    public void delete(int id) {
        getById(id);  // Validates address exists
        repo.deleteById(id);
    }
}