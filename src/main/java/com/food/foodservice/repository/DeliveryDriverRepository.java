package com.food.foodservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.food.foodservice.entity.DeliveryDriver;
import java.util.List;

public interface DeliveryDriverRepository extends JpaRepository<DeliveryDriver, Integer> {
    List<DeliveryDriver> findByDriverName(String driverName);
    List<DeliveryDriver> findByDriverPhone(String driverPhone);
    List<DeliveryDriver> findByDriverVehicle(String driverVehicle);
    List<DeliveryDriver> findByDriverPhoneContaining(String driverPhone);
}