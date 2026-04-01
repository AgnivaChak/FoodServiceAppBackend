package com.food.foodservice.repository;

import com.food.foodservice.TestDataFactory;
import com.food.foodservice.entity.Coupon;
import com.food.foodservice.entity.DeliveryDriver;
import com.food.foodservice.entity.Order;
import com.food.foodservice.entity.OrdersCoupons;
import com.food.foodservice.entity.OrdersCouponsId;
import com.food.foodservice.entity.Restaurant;
import com.food.foodservice.entity.Customer;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class OrdersCouponsRepositoryTest {

    @Autowired
    private OrdersCouponsRepository repository;

    @Autowired
    private CouponRepository couponRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private DeliveryDriverRepository deliveryDriverRepository;

    @Test
    void saveAndFindComposite() {
        
        Coupon coupon = TestDataFactory.coupon();
        coupon.setCouponId(0);
        Coupon savedCoupon = couponRepository.save(coupon);

        
        Customer c = TestDataFactory.customer();
        c.setCustomerId(0);
        Customer savedC = customerRepository.save(c);

        Restaurant r = TestDataFactory.restaurant();
        r.setRestaurantId(0);
        Restaurant savedR = restaurantRepository.save(r);

        DeliveryDriver d = TestDataFactory.driver();
        d.setDriverId(0);
        DeliveryDriver savedD = deliveryDriverRepository.save(d);

        
        Order o = TestDataFactory.order();
        o.setOrderId(0);
        o.setCustomer(savedC);
        o.setRestaurant(savedR);
        o.setDeliveryDriver(savedD);
        Order savedOrder = orderRepository.save(o);

        OrdersCoupons oc = new OrdersCoupons();
        OrdersCouponsId id = new OrdersCouponsId();
        id.setOrderId(savedOrder.getOrderId());
        id.setCouponId(savedCoupon.getCouponId());
        oc.setId(id);
        oc.setOrder(savedOrder);
        oc.setCoupon(savedCoupon);

        OrdersCoupons saved = repository.save(oc);
        assertThat(saved.getId()).isNotNull();
    }
}
