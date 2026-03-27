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
import java.util.stream.Collectors;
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
    
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }


    public Restaurant getRestaurantById(int id) {
        return restaurantRepository.findById(id).orElse(null);
    }

    
    public List<Restaurant> getRestaurantsByName(String restaurantName) {
        return restaurantRepository.findByRestaurantName(restaurantName);
    }

    
    public List<Restaurant> getRestaurantsByPhone(String restaurantPhone) {
        List<Restaurant> restaurants = restaurantRepository.findByRestaurantPhone(restaurantPhone);
        if (restaurants == null || restaurants.isEmpty()) {
            restaurants = restaurantRepository.findByRestaurantPhoneContaining(restaurantPhone);
        }

        if (restaurants == null || restaurants.isEmpty()) {
            String norm = restaurantPhone == null ? "" : restaurantPhone.replaceAll("\\D", "");
            if (!norm.isEmpty()) {
                List<Restaurant> all = restaurantRepository.findAll();
                restaurants = all.stream()
                        .filter(r -> {
                            String p = r.getRestaurantPhone();
                            if (p == null) return false;
                            String pn = p.replaceAll("\\D", "");
                            return pn.contains(norm);
                        })
                        .collect(Collectors.toList());
            }
        }

        return restaurants == null ? List.of() : restaurants;
    }

    
    public Restaurant addRestaurant(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    
    public Restaurant updateRestaurant(int id, Restaurant updatedRestaurant) {
        return restaurantRepository.findById(id).map(restaurant -> {
            restaurant.setRestaurantName(updatedRestaurant.getRestaurantName());
            restaurant.setRestaurantAddress(updatedRestaurant.getRestaurantAddress());
            restaurant.setRestaurantPhone(updatedRestaurant.getRestaurantPhone());
            return restaurantRepository.save(restaurant);
        }).orElse(null);
    }

    
    public void deleteRestaurant(int id) {
        restaurantRepository.deleteById(id);
    }
    
    public List<MenuItem> getMenuByRestaurant(int restaurantId) {
        return menuItemRepository.findByRestaurantId(restaurantId);
    }
    
    
    public List<Rating> getReviewsByRestaurant(int restaurantId) {
        return ratingRepository.findByRestaurant_RestaurantId(restaurantId);
    }

    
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