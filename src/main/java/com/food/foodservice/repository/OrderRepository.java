package com.food.foodservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.food.foodservice.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Integer> {
	List<Order> findByRestaurant_RestaurantId(int restaurantId);

	List<Order> findByDeliveryDriver_DriverId(int driverId);

	List<Order> findByCustomer_CustomerId(int customerId);

	List<Order> findByOrderStatus(String orderStatus);
}