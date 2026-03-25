package com.food.foodservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.food.foodservice.entity.OrdersCoupons;
import com.food.foodservice.entity.OrdersCouponsId;
import java.util.List;

public interface OrdersCouponsRepository 
    extends JpaRepository<OrdersCoupons, OrdersCouponsId> {

    List<OrdersCoupons> findByOrder_OrderId(int orderId);

}