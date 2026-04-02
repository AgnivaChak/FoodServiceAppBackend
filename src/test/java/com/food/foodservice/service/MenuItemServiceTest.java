package com.food.foodservice.service;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.MenuItem;
import com.food.foodservice.repository.MenuItemRepository;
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
class MenuItemServiceTest {

    @Mock
    private MenuItemRepository repository;

    @InjectMocks
    private MenuItemService service;

    @Test
    void addMenuItem() {
        MenuItem m = TestDataFactory.menuItem();
        when(repository.save(any())).thenReturn(m);
        MenuItem saved = service.addMenuItem(m);
        assertThat(saved).isEqualTo(m);
    }

    @Test
    void getMenuItemsByRestaurant() {
        when(repository.findByRestaurantId(1)).thenReturn(List.of(TestDataFactory.menuItem()));
        var list = service.getMenuItemsByRestaurantId(1);
        assertThat(list).isNotEmpty();
    }

    @Test
    void getMenuItemById() {
        when(repository.findById(1)).thenReturn(Optional.of(TestDataFactory.menuItem()));
        var m = service.getMenuItemById(1);
        assertThat(m).isNotNull();
    }
}
