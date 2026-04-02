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

import java.util.List;
import java.util.Optional;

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

    private Order setup() {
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
        return orderRepository.save(o);
    }

    @Test
    void saveAndFind() {
        Order savedOrder = setup();

        Rating rating = TestDataFactory.rating();
        rating.setRatingId(0);
        rating.setOrderId(savedOrder.getOrderId());
        rating.setRestaurantId(savedOrder.getRestaurant().getRestaurantId());

        Rating saved = repository.save(rating);
        assertThat(saved.getRatingId()).isGreaterThan(0);
    }

    @Test
    void findByRestaurantId() {
        Order savedOrder = setup();

        Rating rating = TestDataFactory.rating();
        rating.setRatingId(0);
        rating.setOrderId(savedOrder.getOrderId());
        rating.setRestaurantId(savedOrder.getRestaurant().getRestaurantId());
        repository.save(rating);

        List<Rating> list = repository.findByRestaurantId(savedOrder.getRestaurant().getRestaurantId());
        assertThat(list).isNotEmpty();
    }

    @Test
    void findByCustomerId() {
        Order savedOrder = setup();

        Rating rating = TestDataFactory.rating();
        rating.setRatingId(0);
        rating.setOrderId(savedOrder.getOrderId());
        rating.setRestaurantId(savedOrder.getRestaurant().getRestaurantId());
        repository.save(rating);

        int customerId = savedOrder.getCustomer().getCustomerId();
        List<Rating> list = repository.findByOrder_Customer_CustomerId(customerId);
        assertThat(list).isNotEmpty();
    }

    @Test
    void findByOrderId() {
        Order savedOrder = setup();

        Rating rating = TestDataFactory.rating();
        rating.setRatingId(0);
        rating.setOrderId(savedOrder.getOrderId());
        rating.setRestaurantId(savedOrder.getRestaurant().getRestaurantId());
        repository.save(rating);

        Optional<Rating> found = repository.findByOrderId(savedOrder.getOrderId());
        assertThat(found).isPresent();
    }
}
