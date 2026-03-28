package com.food.foodservice;

import com.food.foodservice.entity.Coupon;
import com.food.foodservice.entity.Customer;
import com.food.foodservice.entity.DeliveryAddress;
import com.food.foodservice.entity.DeliveryDriver;
import com.food.foodservice.entity.MenuItem;
import com.food.foodservice.entity.Order;
import com.food.foodservice.entity.OrderItem;
import com.food.foodservice.entity.OrdersCoupons;
import com.food.foodservice.entity.OrdersCouponsId;
import com.food.foodservice.entity.Rating;
import com.food.foodservice.entity.Restaurant;

import java.time.LocalDate;
import java.time.LocalDateTime;

public final class TestDataFactory {

    private TestDataFactory() {
    }

    public static Coupon coupon() {
        Coupon coupon = new Coupon();
        coupon.setCouponId(1);
        coupon.setCouponCode("SAVE10");
        coupon.setDiscountAmount(10.0);
        coupon.setExpiryDate(LocalDate.now().plusDays(10));
        return coupon;
    }

    public static Customer customer() {
        Customer customer = new Customer();
        customer.setCustomerId(1);
        customer.setCustomerName("Arya");
        customer.setCustomerEmail("arya@example.com");
        customer.setCustomerPhone("9876543210");
        return customer;
    }

    public static Restaurant restaurant() {
        Restaurant restaurant = new Restaurant();
        restaurant.setRestaurantId(1);
        restaurant.setRestaurantName("Spice House");
        restaurant.setRestaurantAddress("Main Street");
        restaurant.setRestaurantPhone("9999999999");
        return restaurant;
    }

    public static DeliveryDriver driver() {
        DeliveryDriver driver = new DeliveryDriver();
        driver.setDriverId(1);
        driver.setDriverName("John Rider");
        driver.setDriverPhone("8888888888");
        driver.setDriverVehicle("Bike");
        return driver;
    }

    public static MenuItem menuItem() {
        MenuItem item = new MenuItem();
        item.setItemId(1);
        item.setItemName("Burger");
        item.setItemDescription("Cheese Burger");
        item.setItemPrice(120.0);
        item.setRestaurantId(1);
        return item;
    }

    public static Order order() {
        Order order = new Order();
        order.setOrderId(1);
        order.setOrderDate(LocalDateTime.now());
        order.setOrderStatus("CREATED");
        order.setCustomer(customer());
        order.setRestaurant(restaurant());
        order.setDeliveryDriver(driver());
        return order;
    }

    public static OrderItem orderItem() {
        OrderItem item = new OrderItem();
        item.setOrderItemId(1);
        item.setOrder(order());
        item.setMenuItem(menuItem());
        item.setQuantity(2);
        return item;
    }

    public static Rating rating() {
        Rating rating = new Rating();
        rating.setRatingId(1);
        rating.setRating(5);
        rating.setReview("Great food");
        rating.setOrderId(1);
        rating.setRestaurantId(1);
        return rating;
    }

    public static DeliveryAddress address() {
        DeliveryAddress address = new DeliveryAddress();
        address.setAddressId(1);
        address.setAddressLine1("Flat 10");
        address.setAddressLine2("Block B");
        address.setCity("Delhi");
        address.setState("Delhi");
        address.setPostalCode("110001");
        address.setCustomer(customer());
        return address;
    }

    public static OrdersCoupons ordersCoupons() {
        OrdersCoupons ordersCoupons = new OrdersCoupons();
        OrdersCouponsId id = new OrdersCouponsId();
        id.setOrderId(1);
        id.setCouponId(1);
        ordersCoupons.setId(id);

        Order order = new Order();
        order.setOrderId(1);
        ordersCoupons.setOrder(order);

        Coupon coupon = new Coupon();
        coupon.setCouponId(1);
        ordersCoupons.setCoupon(coupon);
        return ordersCoupons;
    }
}
