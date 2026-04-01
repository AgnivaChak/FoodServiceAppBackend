package com.food.foodservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.Order;
import com.food.foodservice.service.CustomerService;
import com.food.foodservice.service.DeliveryDriverService;
import com.food.foodservice.service.OrderService;
import com.food.foodservice.service.RestaurantService;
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
class OrderControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private OrderService orderService;

    @MockBean
    private DeliveryDriverService deliveryDriverService;

    @MockBean
    private CustomerService customerService;

    @MockBean
    private RestaurantService restaurantService;

    @Test
    void createOrder_shouldReturnCreated() throws Exception {
        Order order = TestDataFactory.order();
        when(customerService.getCustomerById(1)).thenReturn(TestDataFactory.customer());
        when(restaurantService.getRestaurantById(1)).thenReturn(TestDataFactory.restaurant());
        when(orderService.addOrder(any(Order.class))).thenReturn(order);

        mockMvc.perform(post("/orders")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(order)))
            .andExpect(status().isCreated());
    }

    @Test
    void getAllOrders_shouldReturnOk() throws Exception {
        when(orderService.getAllOrders()).thenReturn(List.of(TestDataFactory.order()));

        mockMvc.perform(get("/orders"))
            .andExpect(status().isOk());
    }

    @Test
    void getOrderById_shouldReturnOk() throws Exception {
        when(orderService.getOrderById(1)).thenReturn(TestDataFactory.order());

        mockMvc.perform(get("/orders/1"))
            .andExpect(status().isOk());
    }

    @Test
    void updateOrder_shouldReturnOk() throws Exception {
        Order order = TestDataFactory.order();
        when(orderService.getOrderById(1)).thenReturn(order);
        when(customerService.getCustomerById(1)).thenReturn(TestDataFactory.customer());
        when(restaurantService.getRestaurantById(1)).thenReturn(TestDataFactory.restaurant());
        when(orderService.updateOrder(org.mockito.ArgumentMatchers.eq(1), any(Order.class))).thenReturn(order);

        mockMvc.perform(put("/orders/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(order)))
            .andExpect(status().isOk());
    }

    @Test
    void getOrdersByStatus_shouldReturnOk() throws Exception {
        when(orderService.getOrdersByStatus("CREATED")).thenReturn(List.of(TestDataFactory.order()));

        mockMvc.perform(get("/orders/search/by-status").param("status", "CREATED"))
            .andExpect(status().isOk());
    }

    @Test
    void getOrdersByCustomer_shouldReturnOk() throws Exception {
        when(orderService.getOrdersByCustomerId(1)).thenReturn(List.of(TestDataFactory.order()));

        mockMvc.perform(get("/orders/search/by-customer").param("customerId", "1"))
            .andExpect(status().isOk());
    }

    @Test
    void getOrdersByRestaurant_shouldReturnOk() throws Exception {
        when(orderService.getOrdersByRestaurantId(1)).thenReturn(List.of(TestDataFactory.order()));

        mockMvc.perform(get("/orders/search/by-restaurant").param("restaurantId", "1"))
            .andExpect(status().isOk());
    }

    @Test
    void getOrdersByDriver_shouldReturnOk() throws Exception {
        when(orderService.getOrdersByDriverId(1)).thenReturn(List.of(TestDataFactory.order()));

        mockMvc.perform(get("/orders/search/by-driver").param("driverId", "1"))
            .andExpect(status().isOk());
    }

    @Test
    void updateOrderStatus_shouldReturnOk() throws Exception {
        Order order = TestDataFactory.order();
        when(orderService.getOrderById(1)).thenReturn(order);
        when(orderService.updateStatus(1, "DELIVERED")).thenReturn(order);

        mockMvc.perform(put("/orders/1/status")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"status\":\"DELIVERED\"}"))
            .andExpect(status().isOk());
    }

    @Test
    void assignDriverToOrder_shouldReturnOk() throws Exception {
        Order order = TestDataFactory.order();
        when(orderService.getOrderById(1)).thenReturn(order);
        when(deliveryDriverService.getDriverById(1)).thenReturn(TestDataFactory.driver());
        when(orderService.assignDriver(1, TestDataFactory.driver())).thenReturn(order);

        mockMvc.perform(put("/orders/1/assignDriver/1"))
            .andExpect(status().isOk());
    }
}
