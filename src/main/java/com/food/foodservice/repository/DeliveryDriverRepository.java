package com.food.foodservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.food.foodservice.entity.DeliveryDriver;

public interface DeliveryDriverRepository extends JpaRepository<DeliveryDriver, Integer> {
}