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

       
        Restaurant r = TestDataFactory.restaurant();
        r.setRestaurantId(0);
        Restaurant savedRestaurant = restaurantRepository.save(r);

        MenuItem m = TestDataFactory.menuItem();
        m.setItemId(0);
        m.setRestaurantId(savedRestaurant.getRestaurantId());

        
        m.setItemPrice(50);              
        m.setItemName("Biriyani");     

        MenuItem saved = repository.save(m);

        
        assertThat(saved.getItemId()).isGreaterThan(0);   

        
        List<MenuItem> items = repository.findByRestaurantId(saved.getRestaurantId());
        assertThat(items).isNotEmpty();

        
        List<MenuItem> items1 = repository.findByItemPriceBetween(0, 100);
        assertThat(items1).isNotEmpty();

        
        List<MenuItem> items2 = repository.findByItemNameContainingIgnoreCase("Biriyani");
        assertThat(items2).isNotEmpty();
    }
}
