package com.food.foodservice.controller;

import com.food.foodservice.entity.Coupon;
import com.food.foodservice.service.CouponService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@RestController
@Validated
@RequestMapping("/coupons")
@RequiredArgsConstructor
public class CouponController {

    
    private final CouponService couponService;

  
    @PostMapping
    public ResponseEntity<?> createCoupon(@Valid @RequestBody Coupon coupon) {
        if (coupon == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Coupon details cannot be empty");
        }
        
        if (coupon.getCouponCode() == null || coupon.getCouponCode().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Coupon code is required");
        }
        
        if (coupon.getDiscountAmount() <= 0) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Discount amount must be greater than 0");
        }
        
        if (coupon.getExpiryDate() == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Expiry date is required");
        }
        
        
        Coupon existing = couponService.getByCouponCode(coupon.getCouponCode());
        if (existing != null) {
            return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body("Coupon code already exists: " + coupon.getCouponCode());
        }
        
        Coupon created = couponService.save(coupon);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(created);
    }

   
    @GetMapping
    public ResponseEntity<List<Coupon>> getAllCoupons() {
        List<Coupon> coupons = couponService.getAll();
        return ResponseEntity.ok(coupons);
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<?> getCouponById(@PathVariable @Positive int id) {
        Coupon coupon = couponService.getById(id);
        if (coupon == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Coupon not found with id: " + id);
        }
        return ResponseEntity.ok(coupon);
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<?> getCouponByCode(@PathVariable String code) {
        Coupon coupon = couponService.getByCouponCode(code);
        if (coupon == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Coupon not found with code: " + code);
        }
        return ResponseEntity.ok(coupon);
    }

    
    @GetMapping("/active")
    public ResponseEntity<List<Coupon>> getActiveCoupons() {
        List<Coupon> activeCoupons = couponService.getActiveCoupons();
        return ResponseEntity.ok(activeCoupons);
    }

    
    @GetMapping("/validate/{code}")
    public ResponseEntity<?> validateCoupon(@PathVariable String code) {
        boolean isValid = couponService.isCouponValid(code);
        if (!isValid) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Coupon is invalid or expired");
        }
        Coupon coupon = couponService.getByCouponCode(code);
        return ResponseEntity.ok(coupon);
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateCoupon(@PathVariable @Positive int id, @Valid @RequestBody Coupon coupon) {
        if (coupon == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Coupon details cannot be empty");
        }
        
        
        if (coupon.getCouponCode() == null || coupon.getCouponCode().trim().isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Coupon code is required and cannot be empty");
        }
        
        if (coupon.getDiscountAmount() <= 0) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Discount amount must be greater than 0");
        }
        
        
        if (coupon.getExpiryDate() == null) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Expiry date is required");
        }
        
        
        java.time.LocalDate today = java.time.LocalDate.now();
        if (coupon.getExpiryDate().isBefore(today)) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Expiry date cannot be in the past");
        }
        
        Coupon updated = couponService.updateCoupon(id, coupon);
        if (updated == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("Coupon not found with id: " + id);
        }
        return ResponseEntity.ok(updated);
    }

    

    @GetMapping("/search/expired-before")
    public ResponseEntity<?> getExpiredCoupons(@RequestParam String date) {
        try {
            LocalDate expiryDate = LocalDate.parse(date);
            List<Coupon> coupons = couponService.getExpiredCouponsBefore(expiryDate);
            if (coupons == null || coupons.isEmpty()) {
                return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("No coupons expired before: " + date);
            }
            return ResponseEntity.ok(coupons);
        } catch (Exception e) {
            return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Invalid date format. Use YYYY-MM-DD");
        }
    }
}
