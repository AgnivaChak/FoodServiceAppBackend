package com.food.foodservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.food.foodservice.entity.Restaurant;
import com.food.foodservice.repository.RestaurantRepository;
import com.food.foodservice.entity.MenuItem;
import com.food.foodservice.entity.Rating;
import com.food.foodservice.repository.MenuItemRepository;
import com.food.foodservice.repository.RatingRepository;
import com.food.foodservice.repository.OrderRepository;
import com.food.foodservice.repository.DeliveryAddressRepository;
import com.food.foodservice.entity.Order;
import com.food.foodservice.entity.DeliveryAddress;
import java.util.Set;
import java.util.HashSet;
import java.util.ArrayList;
@Service
public class RestaurantService {

    @Autowired
    private RestaurantRepository restaurantRepository;
    
    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired
    private RatingRepository ratingRepository;
    
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private DeliveryAddressRepository deliveryAddressRepository;
    // GET ALL
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    // GET BY ID
    public Restaurant getRestaurantById(int id) {
        return restaurantRepository.findById(id).orElse(null);
    }

    // CREATE
    public Restaurant addRestaurant(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    // UPDATE
    public Restaurant updateRestaurant(int id, Restaurant updatedRestaurant) {
        return restaurantRepository.findById(id).map(restaurant -> {
            restaurant.setRestaurantName(updatedRestaurant.getRestaurantName());
            restaurant.setRestaurantAddress(updatedRestaurant.getRestaurantAddress());
            restaurant.setRestaurantPhone(updatedRestaurant.getRestaurantPhone());
            return restaurantRepository.save(restaurant);
        }).orElse(null);
    }

    // DELETE
    public void deleteRestaurant(int id) {
        restaurantRepository.deleteById(id);
    }
    // MENU
    public List<MenuItem> getMenuByRestaurant(int restaurantId) {
        return menuItemRepository.findByRestaurantId(restaurantId);
    }
    
    // RATINGS
    public List<Rating> getReviewsByRestaurant(int restaurantId) {
        return ratingRepository.findByRestaurant_RestaurantId(restaurantId);
    }

    // DELIVERY AREAS: return full DeliveryAddress objects for customers who have orders with this restaurant
    public List<DeliveryAddress> getDeliveryAreasByRestaurant(int restaurantId) {
        List<Order> orders = orderRepository.findByRestaurant_RestaurantId(restaurantId);
        Set<Integer> customerIds = new HashSet<>();
        for (Order o : orders) {
            if (o.getCustomer() != null) customerIds.add(o.getCustomer().getCustomerId());
        }

        List<DeliveryAddress> result = new ArrayList<>();
        Set<Integer> seenAddressIds = new HashSet<>();
        for (Integer cid : customerIds) {
            List<DeliveryAddress> addrs = deliveryAddressRepository.findByCustomer_CustomerId(cid);
            if (addrs != null) {
                for (DeliveryAddress a : addrs) {
                    if (a != null && !seenAddressIds.contains(a.getAddressId())) {
                        seenAddressIds.add(a.getAddressId());
                        result.add(a);
                    }
                }
            }
        }

        return result;
    }
}