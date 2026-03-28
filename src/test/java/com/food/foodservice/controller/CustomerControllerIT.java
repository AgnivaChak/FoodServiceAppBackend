package com.food.foodservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.Customer;
import com.food.foodservice.service.CustomerService;
import com.food.foodservice.service.OrderService;
import com.food.foodservice.service.RatingService;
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
class CustomerControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private CustomerService customerService;

    @MockBean
    private OrderService orderService;

    @MockBean
    private RatingService ratingService;

    @Test
    void createCustomer_shouldReturnCreated() throws Exception {
        Customer customer = TestDataFactory.customer();
        when(customerService.addCustomer(any(Customer.class))).thenReturn(customer);

        mockMvc.perform(post("/customers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(customer)))
            .andExpect(status().isCreated());
    }

    @Test
    void getAllCustomers_shouldReturnOk() throws Exception {
        when(customerService.getAllCustomers()).thenReturn(List.of(TestDataFactory.customer()));

        mockMvc.perform(get("/customers"))
            .andExpect(status().isOk());
    }

    @Test
    void getCustomerById_shouldReturnOk() throws Exception {
        when(customerService.getCustomerById(1)).thenReturn(TestDataFactory.customer());

        mockMvc.perform(get("/customers/1"))
            .andExpect(status().isOk());
    }

    @Test
    void updateCustomer_shouldReturnOk() throws Exception {
        Customer customer = TestDataFactory.customer();
        when(customerService.updateCustomer(org.mockito.ArgumentMatchers.eq(1), any(Customer.class))).thenReturn(customer);

        mockMvc.perform(put("/customers/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(customer)))
            .andExpect(status().isOk());
    }

    @Test
    void getCustomersByName_shouldReturnOk() throws Exception {
        when(customerService.getCustomersByName("Arya")).thenReturn(List.of(TestDataFactory.customer()));

        mockMvc.perform(get("/customers/search/by-name").param("name", "Arya"))
            .andExpect(status().isOk());
    }

    @Test
    void getCustomerOrders_shouldReturnOk() throws Exception {
        when(customerService.getCustomerById(1)).thenReturn(TestDataFactory.customer());
        when(orderService.getOrdersByCustomerId(1)).thenReturn(List.of(TestDataFactory.order()));

        mockMvc.perform(get("/customers/1/orders"))
            .andExpect(status().isOk());
    }

    @Test
    void getCustomerReviews_shouldReturnOk() throws Exception {
        when(customerService.getCustomerById(1)).thenReturn(TestDataFactory.customer());
        when(ratingService.getRatingsByCustomerId(1)).thenReturn(List.of(TestDataFactory.rating()));

        mockMvc.perform(get("/customers/1/reviews"))
            .andExpect(status().isOk());
    }
}
