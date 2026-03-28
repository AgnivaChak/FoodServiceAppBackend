package com.food.foodservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.Restaurant;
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
class RestaurantControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private RestaurantService restaurantService;

    @Test
    void createRestaurant_shouldReturnCreated() throws Exception {
        Restaurant restaurant = TestDataFactory.restaurant();
        when(restaurantService.addRestaurant(any(Restaurant.class))).thenReturn(restaurant);

        mockMvc.perform(post("/restaurants")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(restaurant)))
            .andExpect(status().isCreated());
    }

    @Test
    void getAllRestaurants_shouldReturnOk() throws Exception {
        when(restaurantService.getAllRestaurants()).thenReturn(List.of(TestDataFactory.restaurant()));

        mockMvc.perform(get("/restaurants"))
            .andExpect(status().isOk());
    }

    @Test
    void getRestaurantById_shouldReturnOk() throws Exception {
        when(restaurantService.getRestaurantById(1)).thenReturn(TestDataFactory.restaurant());

        mockMvc.perform(get("/restaurants/1"))
            .andExpect(status().isOk());
    }

    @Test
    void updateRestaurant_shouldReturnOk() throws Exception {
        Restaurant restaurant = TestDataFactory.restaurant();
        when(restaurantService.updateRestaurant(org.mockito.ArgumentMatchers.eq(1), any(Restaurant.class))).thenReturn(restaurant);

        mockMvc.perform(put("/restaurants/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(restaurant)))
            .andExpect(status().isOk());
    }

    @Test
    void getRestaurantsByName_shouldReturnOk() throws Exception {
        when(restaurantService.getRestaurantsByName("Spice House")).thenReturn(List.of(TestDataFactory.restaurant()));

        mockMvc.perform(get("/restaurants/search/by-name").param("name", "Spice House"))
            .andExpect(status().isOk());
    }

    @Test
    void getRestaurantReviews_shouldReturnOk() throws Exception {
        when(restaurantService.getRestaurantById(1)).thenReturn(TestDataFactory.restaurant());
        when(restaurantService.getReviewsByRestaurant(1)).thenReturn(List.of(TestDataFactory.rating()));

        mockMvc.perform(get("/restaurants/1/reviews"))
            .andExpect(status().isOk());
    }

    @Test
    void getDeliveryAreas_shouldReturnOk() throws Exception {
        when(restaurantService.getRestaurantById(1)).thenReturn(TestDataFactory.restaurant());
        when(restaurantService.getDeliveryAreasByRestaurant(1)).thenReturn(List.of(TestDataFactory.address()));

        mockMvc.perform(get("/restaurants/1/delivery-areas"))
            .andExpect(status().isOk());
    }
}
