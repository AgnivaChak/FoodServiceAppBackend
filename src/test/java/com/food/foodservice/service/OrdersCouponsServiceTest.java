package com.food.foodservice.service;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.OrdersCoupons;
import com.food.foodservice.repository.OrdersCouponsRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrdersCouponsServiceTest {

    @Mock
    private OrdersCouponsRepository repository;

    @Mock
    private OrderService orderService;

    @Mock
    private CouponService couponService;

    @InjectMocks
    private OrdersCouponsService service;

    @Test
    void create() {
        OrdersCoupons oc = TestDataFactory.ordersCoupons();
        when(orderService.getOrderById(anyInt())).thenReturn(oc.getOrder());
        when(couponService.getById(anyInt())).thenReturn(oc.getCoupon());
        when(repository.save(any())).thenReturn(oc);
        OrdersCoupons saved = service.save(oc);
        assertThat(saved).isNotNull();
    }

    @Test
    void getById() {
        when(repository.findById(any())).thenReturn(Optional.of(TestDataFactory.ordersCoupons()));
        var oc = service.getById(1,1);
        
        assertThat(oc).isNotNull();
    }
}
