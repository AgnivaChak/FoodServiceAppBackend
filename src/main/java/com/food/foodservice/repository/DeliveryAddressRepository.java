package com.food.foodservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.food.foodservice.entity.DeliveryAddress;
import java.util.List;

public interface DeliveryAddressRepository extends JpaRepository<DeliveryAddress, Integer> {
	List<DeliveryAddress> findByCustomer_CustomerId(int customerId);
	List<DeliveryAddress> findByCity(String city);
	List<DeliveryAddress> findByState(String state);
}