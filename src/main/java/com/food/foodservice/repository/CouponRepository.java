package com.food.foodservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.food.foodservice.entity.Coupon;
import java.util.List;
import java.util.Optional;
import java.time.LocalDate;

public interface CouponRepository extends JpaRepository<Coupon, Integer> {
    
    Optional<Coupon> findByCouponCode(String couponCode);
    
    List<Coupon> findByExpiryDateAfter(LocalDate date);
    
    List<Coupon> findByExpiryDateBefore(LocalDate date);
}