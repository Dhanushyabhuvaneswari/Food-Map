package com.foodmap.Foodmap.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.foodmap.Foodmap.entity.Restaurant;
import com.foodmap.Foodmap.repository.RestaurantRepository;

@Service
public class RestaurantService {

    private final RestaurantRepository repository;

    public RestaurantService(RestaurantRepository repository) {
        this.repository = repository;
    }

    
    public List<Restaurant> getAllRestaurants() {
        return repository.findAll();
    }

    
    public Restaurant getRestaurantById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    
    public Restaurant saveRestaurant(Restaurant restaurant) {
        return repository.save(restaurant);
    }

    
    public Restaurant updateRestaurant(Long id, Restaurant updatedRestaurant) {
        Restaurant restaurant = repository.findById(id).orElseThrow();

        restaurant.setName(updatedRestaurant.getName());
        restaurant.setAddress(updatedRestaurant.getAddress());
        restaurant.setLatitude(updatedRestaurant.getLatitude());
        restaurant.setLongitude(updatedRestaurant.getLongitude());
        restaurant.setRating(updatedRestaurant.getRating());
        restaurant.setCategory(updatedRestaurant.getCategory());
        restaurant.setDescription(updatedRestaurant.getDescription());

        return repository.save(restaurant);
    }

    
    public void deleteRestaurant(Long id) {
        repository.deleteById(id);
    }
}
