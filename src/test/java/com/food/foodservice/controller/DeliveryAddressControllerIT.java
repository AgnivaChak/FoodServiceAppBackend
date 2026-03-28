package com.food.foodservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.DeliveryAddress;
import com.food.foodservice.service.CustomerService;
import com.food.foodservice.service.DeliveryAddressService;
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
class DeliveryAddressControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private DeliveryAddressService deliveryAddressService;

    @MockBean
    private CustomerService customerService;

    @Test
    void addAddress_shouldReturnCreated() throws Exception {
        DeliveryAddress address = TestDataFactory.address();
        when(customerService.getCustomerById(1)).thenReturn(TestDataFactory.customer());
        when(deliveryAddressService.save(any(DeliveryAddress.class))).thenReturn(address);

        mockMvc.perform(post("/customers/1/addresses")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(address)))
            .andExpect(status().isCreated());
    }

    @Test
    void getAddressesByCustomer_shouldReturnOk() throws Exception {
        when(customerService.getCustomerById(1)).thenReturn(TestDataFactory.customer());
        when(deliveryAddressService.getByCustomerId(1)).thenReturn(List.of(TestDataFactory.address()));

        mockMvc.perform(get("/customers/1/addresses"))
            .andExpect(status().isOk());
    }

    @Test
    void getAddressById_shouldReturnOk() throws Exception {
        when(deliveryAddressService.getById(1)).thenReturn(TestDataFactory.address());

        mockMvc.perform(get("/addresses/1"))
            .andExpect(status().isOk());
    }

    @Test
    void updateAddress_shouldReturnOk() throws Exception {
        DeliveryAddress address = TestDataFactory.address();
        when(deliveryAddressService.getById(1)).thenReturn(address);
        when(deliveryAddressService.save(any(DeliveryAddress.class))).thenReturn(address);

        mockMvc.perform(put("/addresses/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(address)))
            .andExpect(status().isOk());
    }

    @Test
    void getAddressesByCity_shouldReturnOk() throws Exception {
        when(deliveryAddressService.getByCity("Delhi")).thenReturn(List.of(TestDataFactory.address()));

        mockMvc.perform(get("/addresses/search/by-city").param("city", "Delhi"))
            .andExpect(status().isOk());
    }

    @Test
    void getAddressesByState_shouldReturnOk() throws Exception {
        when(deliveryAddressService.getByState("Delhi")).thenReturn(List.of(TestDataFactory.address()));

        mockMvc.perform(get("/addresses/search/by-state").param("state", "Delhi"))
            .andExpect(status().isOk());
    }
}
