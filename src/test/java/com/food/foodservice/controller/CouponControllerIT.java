package com.food.foodservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.Coupon;
import com.food.foodservice.exception.ResourceNotFoundException;
import com.food.foodservice.service.CouponService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CouponControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CouponService couponService;

    @Test
    void createCoupon_shouldReturnCreated() throws Exception {
        Coupon coupon = TestDataFactory.coupon();
        when(couponService.getByCouponCode("SAVE10"))
            .thenThrow(new ResourceNotFoundException("Coupon", "code", "SAVE10"));
        when(couponService.save(any(Coupon.class))).thenReturn(coupon);

        mockMvc.perform(post("/coupons")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(coupon)))
            .andExpect(status().isCreated());
    }

    @Test
    void getAllCoupons_shouldReturnOk() throws Exception {
        when(couponService.getAll()).thenReturn(List.of(TestDataFactory.coupon()));

        mockMvc.perform(get("/coupons"))
            .andExpect(status().isOk());
    }

    @Test
    void getCouponById_shouldReturnOk() throws Exception {
        when(couponService.getById(1)).thenReturn(TestDataFactory.coupon());

        mockMvc.perform(get("/coupons/1"))
            .andExpect(status().isOk());
    }

    @Test
    void getCouponByCode_shouldReturnOk() throws Exception {
        when(couponService.getByCouponCode("SAVE10")).thenReturn(TestDataFactory.coupon());

        mockMvc.perform(get("/coupons/code/SAVE10"))
            .andExpect(status().isOk());
    }

    @Test
    void getActiveCoupons_shouldReturnOk() throws Exception {
        when(couponService.getActiveCoupons()).thenReturn(List.of(TestDataFactory.coupon()));

        mockMvc.perform(get("/coupons/active"))
            .andExpect(status().isOk());
    }

    @Test
    void validateCoupon_shouldReturnOk() throws Exception {
        when(couponService.isCouponValid("SAVE10")).thenReturn(true);
        when(couponService.getByCouponCode("SAVE10")).thenReturn(TestDataFactory.coupon());

        mockMvc.perform(get("/coupons/validate/SAVE10"))
            .andExpect(status().isOk());
    }

    @Test
    void updateCoupon_shouldReturnOk() throws Exception {
        Coupon coupon = TestDataFactory.coupon();
        coupon.setExpiryDate(LocalDate.now().plusDays(2));
        when(couponService.updateCoupon(org.mockito.ArgumentMatchers.eq(1), any(Coupon.class))).thenReturn(coupon);

        mockMvc.perform(put("/coupons/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(coupon)))
            .andExpect(status().isOk());
    }

    @Test
    void getExpiredCoupons_shouldReturnOk() throws Exception {
        when(couponService.getExpiredCouponsBefore(LocalDate.parse("2026-01-01")))
            .thenReturn(List.of(TestDataFactory.coupon()));

        mockMvc.perform(get("/coupons/search/expired-before").param("date", "2026-01-01"))
            .andExpect(status().isOk());
    }
}
