package com.food.foodservice.service;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.Coupon;
import com.food.foodservice.repository.CouponRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CouponServiceTest {

    @Mock
    private CouponRepository repository;

    @InjectMocks
    private CouponService service;

    @Test
    void addCoupon() {
        Coupon c = TestDataFactory.coupon();
        when(repository.save(any())).thenReturn(c);
        Coupon saved = service.save(c);
        assertThat(saved).isNotNull();
    }

    @Test
    void getByCode() {
        when(repository.findByCouponCode("SAVE10")).thenReturn(java.util.Optional.of(TestDataFactory.coupon()));
        Coupon c = service.getByCouponCode("SAVE10");
        assertThat(c).isNotNull();
    }

    @Test
    void getById() {
        when(repository.findById(1)).thenReturn(Optional.of(TestDataFactory.coupon()));
        var c = service.getById(1);
        assertThat(c).isNotNull();
    }
}
