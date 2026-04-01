package com.food.foodservice.repository;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.DeliveryDriver;
import com.food.foodservice.entity.Order;
import com.food.foodservice.entity.Rating;
import com.food.foodservice.entity.Restaurant;
import com.food.foodservice.entity.Customer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class RatingRepositoryTest {

    @Autowired
    private RatingRepository repository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private DeliveryDriverRepository deliveryDriverRepository;

    @Test
    void saveAndFind() {
        
        Customer c = TestDataFactory.customer();
        c.setCustomerId(0);
        Customer savedC = customerRepository.save(c);

        Restaurant rstr = TestDataFactory.restaurant();
        rstr.setRestaurantId(0);
        Restaurant savedR = restaurantRepository.save(rstr);

        DeliveryDriver d = TestDataFactory.driver();
        d.setDriverId(0);
        DeliveryDriver savedD = deliveryDriverRepository.save(d);

        
        Order o = TestDataFactory.order();
        o.setOrderId(0);
        o.setCustomer(savedC);
        o.setRestaurant(savedR);
        o.setDeliveryDriver(savedD);
        Order savedOrder = orderRepository.save(o);

        Rating rating = TestDataFactory.rating();
        rating.setRatingId(0);
        rating.setOrderId(savedOrder.getOrderId());
        rating.setRestaurantId(savedR.getRestaurantId());

        Rating saved = repository.save(rating);
        assertThat(saved.getRatingId()).isGreaterThan(0);
    }
}
