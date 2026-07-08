package com.food.foodservice.service;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.Rating;
import com.food.foodservice.repository.RatingRepository;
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
class RatingServiceTest {

    @Mock
    private RatingRepository repository;

    @InjectMocks
    private RatingService service;

    @Test
    void saveRating() {
        Rating r = TestDataFactory.rating();
        when(repository.findByOrderId(r.getOrderId())).thenReturn(Optional.empty());
        when(repository.save(any())).thenReturn(r);
        Rating saved = service.save(r);
        assertThat(saved).isNotNull();
    }

    @Test
    void getById() {
        when(repository.findById(1)).thenReturn(Optional.of(TestDataFactory.rating()));
        var r = service.getById(1);
        assertThat(r).isNotNull();
    }
}
