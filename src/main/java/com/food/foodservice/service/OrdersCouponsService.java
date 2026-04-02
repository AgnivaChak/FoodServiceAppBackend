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

    public OrdersCoupons update(int oldOrderId, int oldCouponId, int newOrderId, int newCouponId) {
        OrdersCoupons existing = getById(oldOrderId, oldCouponId);
        if (existing == null) {
            return null;
        }

        
        var newOrder = orderService.getOrderById(newOrderId);
        var newCoupon = couponService.getById(newCouponId);
        if (newOrder == null || newCoupon == null) {
            return null;
        }

        OrdersCouponsId newId = new OrdersCouponsId();
        newId.setOrderId(newOrderId);
        newId.setCouponId(newCouponId);

        OrdersCoupons replacement = new OrdersCoupons();
        replacement.setId(newId);
        replacement.setOrder(newOrder);
        replacement.setCoupon(newCoupon);

        
        return replace(oldOrderId, oldCouponId, replacement);
    }

    @Transactional
    protected OrdersCoupons replace(int oldOrderId, int oldCouponId, OrdersCoupons replacement) {
        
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
