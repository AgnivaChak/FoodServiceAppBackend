package com.food.foodservice.service;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.DeliveryDriver;
import com.food.foodservice.repository.DeliveryDriverRepository;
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
class DeliveryDriverServiceTest {

    @Mock
    private DeliveryDriverRepository repository;

    @InjectMocks
    private DeliveryDriverService service;

    @Test
    void addDriver() {
        DeliveryDriver d = TestDataFactory.driver();
        when(repository.save(any())).thenReturn(d);
        DeliveryDriver saved = service.addDriver(d);
        assertThat(saved).isNotNull();
    }

    @Test
    void getDriversByName() {
        when(repository.findByDriverName("John Rider")).thenReturn(List.of(TestDataFactory.driver()));
        var list = service.getDriversByName("John Rider");
        assertThat(list).isNotEmpty();
    }

    @Test
    void getDriverById() {
        when(repository.findById(1)).thenReturn(Optional.of(TestDataFactory.driver()));
        var d = service.getDriverById(1);
        assertThat(d).isNotNull();
    }
}
