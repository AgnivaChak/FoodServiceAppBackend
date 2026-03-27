package com.food.foodservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.food.foodservice.entity.OrdersCoupons;
import com.food.foodservice.entity.OrdersCouponsId;

public interface OrdersCouponsRepository 
    extends JpaRepository<OrdersCoupons, OrdersCouponsId> {
    List<OrdersCoupons> findByOrder_OrderId(int orderId);
    List<OrdersCoupons> findByCoupon_CouponId(int couponId);
}