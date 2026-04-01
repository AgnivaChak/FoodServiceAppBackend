package com.food.foodservice.service;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.Order;
import com.food.foodservice.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository repository;

    @InjectMocks
    private OrderService service;

    @Test
    void addOrder() {
        Order o = TestDataFactory.order();
        when(repository.save(any())).thenReturn(o);
        Order saved = service.addOrder(o);
        assertThat(saved).isNotNull();
    }

    @Test
    void getOrderById() {
        when(repository.findById(1)).thenReturn(Optional.of(TestDataFactory.order()));
        var o = service.getOrderById(1);
        assertThat(o).isNotNull();
    }
}
