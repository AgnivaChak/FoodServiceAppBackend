package com.food.foodservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.MenuItem;
import com.food.foodservice.service.MenuItemService;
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
class MenuItemControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private MenuItemService menuItemService;

    @MockBean
    private RestaurantService restaurantService;

    @Test
    void getMenuItemsByRestaurant_shouldReturnOk() throws Exception {
        when(restaurantService.getRestaurantById(1)).thenReturn(TestDataFactory.restaurant());
        when(menuItemService.getMenuItemsByRestaurantId(1)).thenReturn(List.of(TestDataFactory.menuItem()));

        mockMvc.perform(get("/restaurants/1/menu"))
            .andExpect(status().isOk());
    }

    @Test
    void addMenuItem_shouldReturnCreated() throws Exception {
        MenuItem item = TestDataFactory.menuItem();
        when(restaurantService.getRestaurantById(1)).thenReturn(TestDataFactory.restaurant());
        when(menuItemService.addMenuItem(any(MenuItem.class))).thenReturn(item);

        mockMvc.perform(post("/restaurants/1/menu")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(item)))
            .andExpect(status().isCreated());
    }

    @Test
    void getMenuItemById_shouldReturnOk() throws Exception {
        MenuItem item = TestDataFactory.menuItem();
        when(restaurantService.getRestaurantById(1)).thenReturn(TestDataFactory.restaurant());
        when(menuItemService.getMenuItemById(1)).thenReturn(item);

        mockMvc.perform(get("/restaurants/1/menu/1"))
            .andExpect(status().isOk());
    }

    @Test
    void updateMenuItem_shouldReturnOk() throws Exception {
        MenuItem item = TestDataFactory.menuItem();
        when(restaurantService.getRestaurantById(1)).thenReturn(TestDataFactory.restaurant());
        when(menuItemService.getMenuItemById(1)).thenReturn(item);
        when(menuItemService.updateMenuItem(org.mockito.ArgumentMatchers.eq(1), any(MenuItem.class))).thenReturn(item);

        mockMvc.perform(put("/restaurants/1/menu/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(item)))
            .andExpect(status().isOk());
    }

    @Test
    void getMenuItemsByName_shouldReturnOk() throws Exception {
        when(restaurantService.getRestaurantById(1)).thenReturn(TestDataFactory.restaurant());
        when(menuItemService.getMenuItemsByName("Burger")).thenReturn(List.of(TestDataFactory.menuItem()));

        mockMvc.perform(get("/restaurants/1/menu/search/by-name").param("name", "Burger"))
            .andExpect(status().isOk());
    }

    @Test
    void getMenuItemsByPriceRange_shouldReturnOk() throws Exception {
        when(restaurantService.getRestaurantById(1)).thenReturn(TestDataFactory.restaurant());
        when(menuItemService.getMenuItemsByPriceRange(100.0, 150.0)).thenReturn(List.of(TestDataFactory.menuItem()));

        mockMvc.perform(get("/restaurants/1/menu/search/by-price-range")
                .param("minPrice", "100")
                .param("maxPrice", "150"))
            .andExpect(status().isOk());
    }
}
