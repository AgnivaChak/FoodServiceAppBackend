package com.food.foodservice.service;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.Restaurant;
import com.food.foodservice.repository.RestaurantRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RestaurantServiceTest {

    @Mock
    private RestaurantRepository repository;

    @InjectMocks
    private RestaurantService service;

    @Test
    void addRestaurant() {
        Restaurant r = TestDataFactory.restaurant();
        when(repository.save(any())).thenReturn(r);
        Restaurant saved = service.addRestaurant(r);
        assertThat(saved).isNotNull();
    }

    @Test
    void getRestaurantsByName() {
        when(repository.findByRestaurantName("Spice House")).thenReturn(List.of(TestDataFactory.restaurant()));
        var list = service.getRestaurantsByName("Spice House");
        assertThat(list).isNotEmpty();
    }

    @Test
    void getRestaurantById() {
        when(repository.findById(1)).thenReturn(Optional.of(TestDataFactory.restaurant()));
        var r = service.getRestaurantById(1);
        assertThat(r).isNotNull();
    }
}
