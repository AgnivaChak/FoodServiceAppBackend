package com.food.foodservice.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;

import com.food.foodservice.entity.OrdersCoupons;

import com.food.foodservice.service.OrdersCouponsService;


@RestController
@Validated
@RequestMapping("/orderscoupons")
@RequiredArgsConstructor
public class OrdersCouponsController {

    
    private final OrdersCouponsService service;

   

    @GetMapping
    public List<OrdersCoupons> getAll() {
        return service.getAll();
    }

    @PostMapping
    public OrdersCoupons create(@Valid @RequestBody OrdersCoupons obj) {
        return service.save(obj);
    }

    
    @GetMapping("/{orderId}/{couponId}")
    public ResponseEntity<?> getByCompositeKey(@PathVariable @Positive int orderId, @PathVariable @Positive int couponId) {
        OrdersCoupons oc = service.getById(orderId, couponId);
        if (oc == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("OrdersCoupons not found for given orderId and couponId");
        }
        return ResponseEntity.ok(oc);
    }

    

        @PutMapping("/{orderId}/{couponId}")
        public ResponseEntity<?> updateOrdersCoupons(
            @PathVariable @Positive int orderId,
            @PathVariable @Positive int couponId,
            @RequestBody Map<String, Integer> updateMap) {

        if (updateMap == null || updateMap.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Nothing to update");
        }

        OrdersCoupons existing = service.getById(orderId, couponId);
        if (existing == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("OrdersCoupons not found for given orderId and couponId");
        }

        Integer newOrderId = updateMap.get("newOrderId");
        Integer newCouponId = updateMap.get("newCouponId");

        if (newOrderId == null && newCouponId == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Provide newOrderId or newCouponId to update");
        }

        
        int targetOrderId = (newOrderId != null) ? newOrderId : orderId;
        int targetCouponId = (newCouponId != null) ? newCouponId : couponId;

        
        OrdersCoupons updated = service.update(orderId, couponId, targetOrderId, targetCouponId);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Failed to update OrdersCoupons with provided ids");
        }
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/search/by-order")
    public ResponseEntity<?> getByOrderId(@RequestParam @Positive int orderId) {
        List<OrdersCoupons> items = service.getByOrderId(orderId);
        if (items == null || items.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No coupons found for order with id: " + orderId);
        }
        return ResponseEntity.ok(items);
    }

    @GetMapping("/search/by-coupon")
    public ResponseEntity<?> getByCouponId(@RequestParam @Positive int couponId) {
        List<OrdersCoupons> items = service.getByCouponId(couponId);
        if (items == null || items.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No orders found for coupon with id: " + couponId);
        }
        return ResponseEntity.ok(items);
    }
}