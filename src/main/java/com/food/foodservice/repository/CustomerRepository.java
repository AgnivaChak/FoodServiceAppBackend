package com.food.foodservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.food.foodservice.entity.Customer;
import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    List<Customer> findByCustomerName(String customerName);
    List<Customer> findByCustomerPhone(String customerPhone);
    List<Customer> findByCustomerPhoneContaining(String customerPhone);
}