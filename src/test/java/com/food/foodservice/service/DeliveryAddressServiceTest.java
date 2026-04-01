package com.food.foodservice.service;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.DeliveryAddress;
import com.food.foodservice.repository.DeliveryAddressRepository;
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
class DeliveryAddressServiceTest {

    @Mock
    private DeliveryAddressRepository repository;

    @InjectMocks
    private DeliveryAddressService service;

    @Test
    void saveAddress() {
        DeliveryAddress a = TestDataFactory.address();
        when(repository.save(any())).thenReturn(a);
        DeliveryAddress saved = service.save(a);
        assertThat(saved).isNotNull();
    }

    @Test
    void getByCity() {
        when(repository.findByCity("Delhi")).thenReturn(List.of(TestDataFactory.address()));
        var list = service.getByCity("Delhi");
        assertThat(list).isNotEmpty();
    }

    @Test
    void getById() {
        when(repository.findById(1)).thenReturn(Optional.of(TestDataFactory.address()));
        var a = service.getById(1);
        assertThat(a).isNotNull();
    }
}
