package com.food.foodservice.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;

import com.food.foodservice.entity.OrdersCoupons;
import com.food.foodservice.exception.ResourceNotFoundException;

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
        if (obj == null) {
            throw new IllegalArgumentException("OrdersCoupons details cannot be empty");
        }

        if (obj.getOrder() == null || obj.getOrder().getOrderId() <= 0) {
            throw new IllegalArgumentException("Valid order_id is required");
        }
        if (obj.getCoupon() == null || obj.getCoupon().getCouponId() <= 0) {
            throw new IllegalArgumentException("Valid coupon_id is required");
        }
        return service.save(obj);
    }

    @GetMapping("/{orderId}/{couponId}")
    public ResponseEntity<OrdersCoupons> getByCompositeKey(@PathVariable @Positive int orderId, @PathVariable @Positive int couponId) {
        OrdersCoupons oc = service.getById(orderId, couponId);
        if (oc == null) {
            throw new ResourceNotFoundException("OrdersCoupons", "orderId,couponId", orderId + "," + couponId);
        }
        return ResponseEntity.ok(oc);
    }

    @PutMapping("/{orderId}/{couponId}")
    public ResponseEntity<OrdersCoupons> updateOrdersCoupons(
        @PathVariable @Positive int orderId,
        @PathVariable @Positive int couponId,
        @RequestBody Map<String, Integer> updateMap) {

        OrdersCoupons existing = service.getById(orderId, couponId);
        if (existing == null) {
            throw new ResourceNotFoundException("OrdersCoupons", "orderId,couponId", orderId + "," + couponId);
        }

        if (updateMap == null || updateMap.isEmpty()) {
            throw new IllegalArgumentException("Nothing to update");
        }

        Integer newOrderId = updateMap.get("newOrderId");
        Integer newCouponId = updateMap.get("newCouponId");

        if (newOrderId == null && newCouponId == null) {
            throw new IllegalArgumentException("Provide newOrderId or newCouponId to update");
        }

        int targetOrderId = (newOrderId != null) ? newOrderId : orderId;
        int targetCouponId = (newCouponId != null) ? newCouponId : couponId;

        OrdersCoupons updated = service.update(orderId, couponId, targetOrderId, targetCouponId);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/search/by-order")
    public ResponseEntity<List<OrdersCoupons>> getByOrderId(@RequestParam @Positive int orderId) {
        List<OrdersCoupons> items = service.getByOrderId(orderId);
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("No order coupons found for order with id: " + orderId);
        }
        return ResponseEntity.ok(items);
    }

    @GetMapping("/search/by-coupon")
    public ResponseEntity<List<OrdersCoupons>> getByCouponId(@RequestParam @Positive int couponId) {
        List<OrdersCoupons> items = service.getByCouponId(couponId);
        if (items == null || items.isEmpty()) {
            throw new IllegalArgumentException("No order coupons found for coupon with id: " + couponId);
        }
        return ResponseEntity.ok(items);
    }
}
