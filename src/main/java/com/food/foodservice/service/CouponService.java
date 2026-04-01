package com.food.foodservice.service;

import java.util.List;
import java.time.LocalDate;

import org.springframework.stereotype.Service;

import com.food.foodservice.entity.Coupon;
import com.food.foodservice.repository.CouponRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CouponService {

    
    private final CouponRepository repo;

    public List<Coupon> getAll() {
        return repo.findAll();
    }

    public Coupon getById(int id) {
        return repo.findById(id).orElse(null);
    }
    
    public Coupon getByCouponCode(String couponCode) {
        return repo.findByCouponCode(couponCode).orElse(null);
    }
    
    public List<Coupon> getActiveCoupons() {
        return repo.findByExpiryDateAfter(LocalDate.now());
    }

    public List<Coupon> getExpiredCouponsBefore(LocalDate date) {
        return repo.findByExpiryDateBefore(date);
    }
    
    public boolean isCouponValid(String couponCode) {
        Coupon coupon = getByCouponCode(couponCode);
        if (coupon == null) {
            return false;
        }
        return coupon.getExpiryDate().isAfter(LocalDate.now());
    }

    public Coupon save(Coupon coupon) {
        return repo.save(coupon);
    }

    public Coupon updateCoupon(int id, Coupon updatedCoupon) {
        return repo.findById(id).map(coupon -> {
            coupon.setCouponCode(updatedCoupon.getCouponCode());
            coupon.setDiscountAmount(updatedCoupon.getDiscountAmount());
            coupon.setExpiryDate(updatedCoupon.getExpiryDate());
            return repo.save(coupon);
        }).orElse(null);
    }

    // public void delete(int id) {
    //     repo.deleteById(id);
    // }
}