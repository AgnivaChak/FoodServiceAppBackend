package com.food.foodservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.food.foodservice.entity.Coupon;

public interface CouponRepository extends JpaRepository<Coupon, Integer> {
}