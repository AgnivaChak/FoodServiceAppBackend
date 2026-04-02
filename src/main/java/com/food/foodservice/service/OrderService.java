package com.food.foodservice.service;
//Update version 2/4
import java.util.List;

import org.springframework.stereotype.Service;

import com.food.foodservice.entity.Restaurant;
import com.food.foodservice.repository.RestaurantRepository;

import lombok.RequiredArgsConstructor;

import com.food.foodservice.entity.MenuItem;
import com.food.foodservice.entity.Rating;
import com.food.foodservice.exception.ResourceNotFoundException;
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
@RequiredArgsConstructor
public class RestaurantService {

    
    private final RestaurantRepository restaurantRepository;
    
    
    private final MenuItemRepository menuItemRepository;

    
    private final RatingRepository ratingRepository;
    
    
    private final OrderRepository orderRepository;

    
    private final DeliveryAddressRepository deliveryAddressRepository;
    
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    
    public Restaurant getRestaurantById(int id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Restaurant", "id", id));
    }

    public List<Restaurant> getRestaurantsByName(String restaurantName) {
        return restaurantRepository.findByRestaurantName(restaurantName);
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
        }).orElseThrow(() -> new ResourceNotFoundException("Restaurant", "id", id));
    }

    
    public void deleteRestaurant(int id) {
        restaurantRepository.deleteById(id);
    }
    
    public List<MenuItem> getMenuByRestaurant(int restaurantId) {
        return menuItemRepository.findByRestaurantId(restaurantId);
    }
    
    
    public List<Rating> getReviewsByRestaurant(int restaurantId) {
        return ratingRepository.findByRestaurantId(restaurantId);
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
