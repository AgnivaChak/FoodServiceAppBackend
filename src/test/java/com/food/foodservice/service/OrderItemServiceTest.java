package com.food.foodservice.service;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.OrderItem;
import com.food.foodservice.repository.OrderItemRepository;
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
class OrderItemServiceTest {

    @Mock
    private OrderItemRepository repository;

    @InjectMocks
    private OrderItemService service;

    @Test
    void addOrderItem() {
        OrderItem it = TestDataFactory.orderItem();
        when(repository.save(any())).thenReturn(it);
        OrderItem saved = service.save(it);
        assertThat(saved).isNotNull();
    }

    @Test
    void getById() {
        when(repository.findById(1)).thenReturn(Optional.of(TestDataFactory.orderItem()));
        var it = service.getById(1);
        assertThat(it).isNotNull();
    }
}
