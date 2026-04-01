
package com.food.foodservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.Rating;
import com.food.foodservice.service.OrderService;
import com.food.foodservice.service.RatingService;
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
class RatingControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private RatingService ratingService;

    @MockBean
    private OrderService orderService;

    @MockBean
    private RestaurantService restaurantService;

    @Test
    void createRating_shouldReturnCreated() throws Exception {
        Rating rating = TestDataFactory.rating();
        when(orderService.getOrderById(1)).thenReturn(TestDataFactory.order());
        when(restaurantService.getRestaurantById(1)).thenReturn(TestDataFactory.restaurant());
        when(ratingService.save(any(Rating.class))).thenReturn(rating);

        mockMvc.perform(post("/ratings")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(rating)))
            .andExpect(status().isCreated());
    }

    @Test
    void getAllRatings_shouldReturnOk() throws Exception {
        when(ratingService.getAll()).thenReturn(List.of(TestDataFactory.rating()));

        mockMvc.perform(get("/ratings"))
            .andExpect(status().isOk());
    }

    @Test
    void getRatingById_shouldReturnOk() throws Exception {
        when(ratingService.getById(1)).thenReturn(TestDataFactory.rating());

        mockMvc.perform(get("/ratings/1"))
            .andExpect(status().isOk());
    }

    @Test
    void getRatingByOrderId_shouldReturnOk() throws Exception {
        when(orderService.getOrderById(1)).thenReturn(TestDataFactory.order());
        when(ratingService.getByOrderId(1)).thenReturn(TestDataFactory.rating());

        mockMvc.perform(get("/ratings/orders/1/rating"))
            .andExpect(status().isOk());
    }

    @Test
    void updateRating_shouldReturnOk() throws Exception {
        Rating rating = TestDataFactory.rating();
        when(ratingService.getById(1)).thenReturn(rating);
        when(orderService.getOrderById(1)).thenReturn(TestDataFactory.order());
        when(restaurantService.getRestaurantById(1)).thenReturn(TestDataFactory.restaurant());
        when(ratingService.updateRating(1, rating)).thenReturn(rating);

        mockMvc.perform(put("/ratings/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(rating)))
            .andExpect(status().isOk());
    }

    @Test
    void getRatingsByRestaurant_shouldReturnOk() throws Exception {
        when(ratingService.getRatingsByRestaurantId(1)).thenReturn(List.of(TestDataFactory.rating()));

        mockMvc.perform(get("/ratings/search/by-restaurant").param("restaurantId", "1"))
            .andExpect(status().isOk());
    }

    @Test
    void getRatingsByCustomer_shouldReturnOk() throws Exception {
        when(ratingService.getRatingsByCustomerId(1)).thenReturn(List.of(TestDataFactory.rating()));

        mockMvc.perform(get("/ratings/search/by-customer").param("customerId", "1"))
            .andExpect(status().isOk());
    }
}
