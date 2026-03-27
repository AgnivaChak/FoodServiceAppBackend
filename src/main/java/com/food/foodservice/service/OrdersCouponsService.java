package com.food.foodservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.food.foodservice.entity.OrdersCoupons;
import com.food.foodservice.entity.OrdersCouponsId;
import com.food.foodservice.repository.OrdersCouponsRepository;

@Service
public class OrdersCouponsService {

    @Autowired
    private OrdersCouponsRepository repo;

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
        
        OrdersCouponsId oldId = new OrdersCouponsId();
        oldId.setOrderId(oldOrderId);
        oldId.setCouponId(oldCouponId);
        repo.deleteById(oldId);
        
        
        return null;
    }

    public void delete(int orderId, int couponId) {
        OrdersCouponsId id = new OrdersCouponsId();
        id.setOrderId(orderId);
        id.setCouponId(couponId);
        repo.deleteById(id);
    }
}