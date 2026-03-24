package com.food.foodservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.food.foodservice.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}