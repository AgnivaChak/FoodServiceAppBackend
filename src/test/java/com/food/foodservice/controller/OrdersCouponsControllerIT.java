package com.food.foodservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.OrdersCoupons;
import com.food.foodservice.service.CouponService;
import com.food.foodservice.service.OrderService;
import com.food.foodservice.service.OrdersCouponsService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class OrdersCouponsControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private OrdersCouponsService service;

    @MockBean
    private OrderService orderService;

    @MockBean
    private CouponService couponService;

    @Test
    void getAll_shouldReturnOk() throws Exception {
        when(service.getAll()).thenReturn(List.of(TestDataFactory.ordersCoupons()));

        mockMvc.perform(get("/orderscoupons"))
            .andExpect(status().isOk());
    }

    @Test
    void create_shouldReturnOk() throws Exception {
        OrdersCoupons association = TestDataFactory.ordersCoupons();
        when(service.save(any(OrdersCoupons.class))).thenReturn(association);

        mockMvc.perform(post("/orderscoupons")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(association)))
            .andExpect(status().isOk());
    }

    @Test
    void getByCompositeKey_shouldReturnOk() throws Exception {
        when(service.getById(1, 1)).thenReturn(TestDataFactory.ordersCoupons());

        mockMvc.perform(get("/orderscoupons/1/1"))
            .andExpect(status().isOk());
    }

    @Test
    void updateOrdersCoupons_shouldReturnOk() throws Exception {
        OrdersCoupons association = TestDataFactory.ordersCoupons();
        when(service.getById(1, 1)).thenReturn(association);
        when(orderService.getOrderById(2)).thenReturn(TestDataFactory.order());
        when(couponService.getById(3)).thenReturn(TestDataFactory.coupon());
        when(service.save(any(OrdersCoupons.class))).thenReturn(association);

        mockMvc.perform(put("/orderscoupons/1/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"newOrderId\":2,\"newCouponId\":3}"))
            .andExpect(status().isOk());
    }

    @Test
    void getByOrderId_shouldReturnOk() throws Exception {
        when(service.getByOrderId(1)).thenReturn(List.of(TestDataFactory.ordersCoupons()));

        mockMvc.perform(get("/orderscoupons/search/by-order").param("orderId", "1"))
            .andExpect(status().isOk());
    }

    @Test
    void getByCouponId_shouldReturnOk() throws Exception {
        when(service.getByCouponId(1)).thenReturn(List.of(TestDataFactory.ordersCoupons()));

        mockMvc.perform(get("/orderscoupons/search/by-coupon").param("couponId", "1"))
            .andExpect(status().isOk());
    }
}
