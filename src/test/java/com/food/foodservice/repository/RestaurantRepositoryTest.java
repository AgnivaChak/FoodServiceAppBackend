package com.food.foodservice.repository;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.Restaurant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class RestaurantRepositoryTest {

    @Autowired
    private RestaurantRepository repository;

    @Test
    void saveAndFindByName() {
        Restaurant r = TestDataFactory.restaurant();
        r.setRestaurantId(0);
        Restaurant saved = repository.save(r);
        assertThat(saved.getRestaurantId()).isGreaterThan(0);

        List<Restaurant> byName = repository.findByRestaurantName(saved.getRestaurantName());
        assertThat(byName).isNotEmpty();
    }
}
