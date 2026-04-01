package com.food.foodservice.repository;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.DeliveryDriver;
import com.food.foodservice.entity.MenuItem;
import com.food.foodservice.entity.Order;
import com.food.foodservice.entity.OrderItem;
import com.food.foodservice.entity.Restaurant;
import com.food.foodservice.entity.Customer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class OrderItemRepositoryTest {

    @Autowired
    private OrderItemRepository repository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private DeliveryDriverRepository deliveryDriverRepository;

    @Test
    void saveAndFindByOrder() {
      
        Restaurant r = TestDataFactory.restaurant();
        r.setRestaurantId(0);
        Restaurant savedR = restaurantRepository.save(r);

        MenuItem m = TestDataFactory.menuItem();
        m.setItemId(0);
        m.setRestaurantId(savedR.getRestaurantId());
        MenuItem savedM = menuItemRepository.save(m);

        
        Customer c = TestDataFactory.customer();
        c.setCustomerId(0);
        Customer savedC = customerRepository.save(c);

        DeliveryDriver d = TestDataFactory.driver();
        d.setDriverId(0);
        DeliveryDriver savedD = deliveryDriverRepository.save(d);

        
        Order o = TestDataFactory.order();
        o.setOrderId(0);
        o.setCustomer(savedC);
        o.setRestaurant(savedR);
        o.setDeliveryDriver(savedD);
        Order savedO = orderRepository.save(o);

        
        OrderItem it = TestDataFactory.orderItem();
        it.setOrderItemId(0);
        it.setOrder(savedO);
        it.setMenuItem(savedM);
        OrderItem saved = repository.save(it);
        assertThat(saved.getOrderItemId()).isGreaterThan(0);

        List<OrderItem> items = repository.findByOrder_OrderId(saved.getOrder().getOrderId());
        assertThat(items).isNotEmpty();
    }
}
