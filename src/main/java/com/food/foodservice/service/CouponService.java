package com.food.foodservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.food.foodservice.entity.Coupon;
import com.food.foodservice.repository.CouponRepository;

@Service
public class CouponService {

    @Autowired
    private CouponRepository repo;

    public List<Coupon> getAll() {
        return repo.findAll();
    }

    public Coupon save(Coupon coupon) {
        return repo.save(coupon);
    }
    public Coupon getById(int id) {
        return repo.findById(id).orElse(null);
    }

    public void delete(int id) {
        repo.deleteById(id);
    }
}