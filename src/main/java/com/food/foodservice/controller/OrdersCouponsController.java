package com.food.foodservice.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.food.foodservice.entity.OrdersCoupons;
import com.food.foodservice.entity.Order;
import com.food.foodservice.entity.Coupon;
import com.food.foodservice.service.OrdersCouponsService;
import com.food.foodservice.service.OrderService;
import com.food.foodservice.service.CouponService;

@RestController
@RequestMapping("/orderscoupons")
public class OrdersCouponsController {

    @Autowired
    private OrdersCouponsService service;

    @Autowired
    private OrderService orderService;

    @Autowired
    private CouponService couponService;

    @GetMapping
    public List<OrdersCoupons> getAll() {
        return service.getAll();
    }

    @PostMapping
    public OrdersCoupons create(@RequestBody OrdersCoupons obj) {
        return service.save(obj);
    }

    
    @GetMapping("/{orderId}/{couponId}")
    public ResponseEntity<?> getByCompositeKey(@PathVariable int orderId, @PathVariable int couponId) {
        OrdersCoupons oc = service.getById(orderId, couponId);
        if (oc == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("OrdersCoupons not found for given orderId and couponId");
        }
        return ResponseEntity.ok(oc);
    }

    

    @PutMapping("/{orderId}/{couponId}")
    public ResponseEntity<?> updateOrdersCoupons(
            @PathVariable int orderId,
            @PathVariable int couponId,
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

        if (newOrderId != null) {
            Order newOrder = orderService.getOrderById(newOrderId);
            if (newOrder == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Order not found with id: " + newOrderId);
            }
            existing.setOrder(newOrder);
        }

        if (newCouponId != null) {
            Coupon newCoupon = couponService.getById(newCouponId);
            if (newCoupon == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Coupon not found with id: " + newCouponId);
            }
            existing.setCoupon(newCoupon);
        }

    
        OrdersCoupons updated = service.save(existing);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/search/by-order")
    public ResponseEntity<?> getByOrderId(@RequestParam int orderId) {
        List<OrdersCoupons> items = service.getByOrderId(orderId);
        if (items == null || items.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No coupons found for order with id: " + orderId);
        }
        return ResponseEntity.ok(items);
    }

    @GetMapping("/search/by-coupon")
    public ResponseEntity<?> getByCouponId(@RequestParam int couponId) {
        List<OrdersCoupons> items = service.getByCouponId(couponId);
        if (items == null || items.isEmpty()) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No orders found for coupon with id: " + couponId);
        }
        return ResponseEntity.ok(items);
    }
}