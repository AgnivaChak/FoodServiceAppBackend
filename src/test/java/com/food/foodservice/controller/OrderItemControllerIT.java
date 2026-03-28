package com.food.foodservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.OrderItem;
import com.food.foodservice.service.MenuItemService;
import com.food.foodservice.service.OrderItemService;
import com.food.foodservice.service.OrderService;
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
class OrderItemControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private OrderItemService orderItemService;

    @MockBean
    private OrderService orderService;

    @MockBean
    private MenuItemService menuItemService;

    @Test
    void addOrderItem_shouldReturnCreated() throws Exception {
        OrderItem orderItem = TestDataFactory.orderItem();
        when(orderService.getOrderById(1)).thenReturn(TestDataFactory.order());
        when(menuItemService.getMenuItemById(1)).thenReturn(TestDataFactory.menuItem());
        when(orderItemService.save(any(OrderItem.class))).thenReturn(orderItem);

        mockMvc.perform(post("/orders/1/items")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(orderItem)))
            .andExpect(status().isCreated());
    }

    @Test
    void getOrderItems_shouldReturnOk() throws Exception {
        when(orderService.getOrderById(1)).thenReturn(TestDataFactory.order());
        when(orderItemService.getByOrderId(1)).thenReturn(List.of(TestDataFactory.orderItem()));

        mockMvc.perform(get("/orders/1/items"))
            .andExpect(status().isOk());
    }

    @Test
    void getOrderItemById_shouldReturnOk() throws Exception {
        when(orderItemService.getById(1)).thenReturn(TestDataFactory.orderItem());

        mockMvc.perform(get("/order-items/1"))
            .andExpect(status().isOk());
    }

    @Test
    void updateOrderItem_shouldReturnOk() throws Exception {
        OrderItem orderItem = TestDataFactory.orderItem();
        when(orderItemService.getById(1)).thenReturn(orderItem);
        when(orderService.getOrderById(1)).thenReturn(TestDataFactory.order());
        when(menuItemService.getMenuItemById(1)).thenReturn(TestDataFactory.menuItem());
        when(orderItemService.save(any(OrderItem.class))).thenReturn(orderItem);

        mockMvc.perform(put("/order-items/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(orderItem)))
            .andExpect(status().isOk());
    }

    @Test
    void getOrderItemsByItem_shouldReturnOk() throws Exception {
        when(orderItemService.getByItemId(1)).thenReturn(List.of(TestDataFactory.orderItem()));

        mockMvc.perform(get("/order-items/search/by-item").param("itemId", "1"))
            .andExpect(status().isOk());
    }
}
