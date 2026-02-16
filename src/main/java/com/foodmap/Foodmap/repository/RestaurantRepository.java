package com.foodmap.Foodmap.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.foodmap.Foodmap.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
}

