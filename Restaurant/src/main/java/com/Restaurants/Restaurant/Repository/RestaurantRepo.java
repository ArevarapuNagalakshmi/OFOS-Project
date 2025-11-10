package com.Restaurants.Restaurant.Repository;

import com.Restaurants.Restaurant.Entity.Restaurants;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RestaurantRepo extends JpaRepository<Restaurants,Long> {
    Restaurants findByid(Long id);
}
