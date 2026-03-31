package com.food.foodservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.DeliveryDriver;
import com.food.foodservice.service.DeliveryDriverService;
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
class DeliveryDriverControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private DeliveryDriverService deliveryDriverService;

    @MockBean
    private OrderService orderService;

    @Test
    void createDriver_shouldReturnCreated() throws Exception {
        DeliveryDriver driver = TestDataFactory.driver();
        when(deliveryDriverService.addDriver(any(DeliveryDriver.class))).thenReturn(driver);

        mockMvc.perform(post("/drivers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(driver)))
            .andExpect(status().isCreated());
    }

    @Test
    void getAllDrivers_shouldReturnOk() throws Exception {
        when(deliveryDriverService.getAllDrivers()).thenReturn(List.of(TestDataFactory.driver()));

        mockMvc.perform(get("/drivers"))
            .andExpect(status().isOk());
    }

    @Test
    void getDriverById_shouldReturnOk() throws Exception {
        when(deliveryDriverService.getDriverById(1)).thenReturn(TestDataFactory.driver());

        mockMvc.perform(get("/drivers/1"))
            .andExpect(status().isOk());
    }

    @Test
    void updateDriver_shouldReturnOk() throws Exception {
        DeliveryDriver driver = TestDataFactory.driver();
        when(deliveryDriverService.updateDriver(org.mockito.ArgumentMatchers.eq(1), any(DeliveryDriver.class))).thenReturn(driver);

        mockMvc.perform(put("/drivers/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(driver)))
            .andExpect(status().isOk());
    }

    @Test
    void getDriversByName_shouldReturnOk() throws Exception {
        when(deliveryDriverService.getDriversByName("John Rider")).thenReturn(List.of(TestDataFactory.driver()));

        mockMvc.perform(get("/drivers/search/by-name").param("name", "John Rider"))
            .andExpect(status().isOk());
    }

    @Test
    void getDriverOrders_shouldReturnOk() throws Exception {
        when(deliveryDriverService.getDriverById(1)).thenReturn(TestDataFactory.driver());
        when(orderService.getOrdersByDriverId(1)).thenReturn(List.of(TestDataFactory.order()));

        mockMvc.perform(get("/drivers/1/orders"))
            .andExpect(status().isOk());
    }
}
