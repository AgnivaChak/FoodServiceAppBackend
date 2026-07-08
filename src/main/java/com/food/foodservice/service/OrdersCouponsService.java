package com.food.foodservice.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.food.foodservice.entity.OrdersCoupons;
import com.food.foodservice.entity.OrdersCouponsId;
import com.food.foodservice.repository.OrdersCouponsRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OrdersCouponsService {

    private final OrdersCouponsRepository repo;

    
    private final OrderService orderService;

    
    private final CouponService couponService;

    public List<OrdersCoupons> getAll() {
        return repo.findAll();
    }

    public List<OrdersCoupons> getByOrderId(int orderId) {
        return repo.findByOrder_OrderId(orderId);
    }

    public List<OrdersCoupons> getByCouponId(int couponId) {
        return repo.findByCoupon_CouponId(couponId);
    }

    public OrdersCoupons save(OrdersCoupons obj) {
        if (obj == null) {
            throw new IllegalArgumentException("OrdersCoupons details cannot be empty");
        }
        if (obj.getOrder() == null || obj.getOrder().getOrderId() <= 0) {
            throw new IllegalArgumentException("Valid order is required");
        }
        if (obj.getCoupon() == null || obj.getCoupon().getCouponId() <= 0) {
            throw new IllegalArgumentException("Valid coupon is required");
        }
        orderService.getOrderById(obj.getOrder().getOrderId());
        couponService.getById(obj.getCoupon().getCouponId());
        OrdersCouponsId id = new OrdersCouponsId();
        id.setOrderId(obj.getOrder().getOrderId());
        id.setCouponId(obj.getCoupon().getCouponId());
        obj.setId(id);
        return repo.save(obj);
    }

    public OrdersCoupons getById(int orderId, int couponId) {
        OrdersCouponsId id = new OrdersCouponsId();
        id.setOrderId(orderId);
        id.setCouponId(couponId);
        return repo.findById(id).orElse(null);
    }

    @Transactional
    public OrdersCoupons update(int oldOrderId, int oldCouponId, int newOrderId, int newCouponId) {
        OrdersCoupons existing = getById(oldOrderId, oldCouponId);
        if (existing == null) {
            return null;
        }

        var newOrder = orderService.getOrderById(newOrderId);
        var newCoupon = couponService.getById(newCouponId);

        OrdersCouponsId newId = new OrdersCouponsId();
        newId.setOrderId(newOrderId);
        newId.setCouponId(newCouponId);

        OrdersCoupons replacement = new OrdersCoupons();
        replacement.setId(newId);
        replacement.setOrder(newOrder);
        replacement.setCoupon(newCoupon);

        if (oldOrderId == newOrderId && oldCouponId == newCouponId) {
            return repo.save(replacement);
        }

        OrdersCoupons saved = repo.save(replacement);

        OrdersCouponsId oldId = new OrdersCouponsId();
        oldId.setOrderId(oldOrderId);
        oldId.setCouponId(oldCouponId);
        repo.deleteById(oldId);
        return saved;
    }

    // public void delete(int orderId, int couponId) {
    //     OrdersCouponsId id = new OrdersCouponsId();
    //     id.setOrderId(orderId);
    //     id.setCouponId(couponId);
    //     repo.deleteById(id);
    // }
}
