package com.food.foodservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.food.foodservice.entity.DeliveryAddress;
import com.food.foodservice.repository.DeliveryAddressRepository;

@Service
public class DeliveryAddressService {

    @Autowired
    private DeliveryAddressRepository repo;

    public List<DeliveryAddress> getAll() {
        return repo.findAll();
    }

    public List<DeliveryAddress> getByCustomerId(int customerId) {
        return repo.findByCustomer_CustomerId(customerId);
    }

    public DeliveryAddress getById(int id) {
        return repo.findById(id).orElse(null);
    }

    public DeliveryAddress save(DeliveryAddress address) {
        return repo.save(address);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }
}