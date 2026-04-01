package com.food.foodservice.repository;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.MenuItem;
import com.food.foodservice.entity.Restaurant;

import org.springframework.beans.factory.annotation.Autowired;
import org.junit.jupiter.api.Test;

import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class MenuItemRepositoryTest {

    @Autowired
    private MenuItemRepository repository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Test
    void saveAndFindByRestaurant() {
        MenuItem m = TestDataFactory.menuItem();
        m.setItemId(0);
        Restaurant r = TestDataFactory.restaurant();
        r.setRestaurantId(0);
        Restaurant savedRestaurant = restaurantRepository.save(r);
        m.setRestaurantId(savedRestaurant.getRestaurantId());

        MenuItem saved = repository.save(m);
        assertThat(saved.getItemId()).isGreaterThan(0);

        List<MenuItem> items = repository.findByRestaurantId(saved.getRestaurantId());
        assertThat(items).isNotEmpty();
    }
}
