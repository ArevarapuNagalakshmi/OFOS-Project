package com.Restaurants.Restaurant.Controller;

import com.Restaurants.Restaurant.Dto.APIResponseDto;
import com.Restaurants.Restaurant.Dto.RestaurantDto;
import com.Restaurants.Restaurant.Services.RestaurantServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/restaurants")
public class RestaurantController {
    @Autowired
    private RestaurantServices restaurantServices;

    @PostMapping("/saverestaurants")
    public ResponseEntity<RestaurantDto> saveRestaurant(@RequestBody RestaurantDto restaurantDto) {
        RestaurantDto restaurantDto1 = restaurantServices.saveRestaurant(restaurantDto);
        return new ResponseEntity<>(restaurantDto1, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponseDto> getRestaurant(@PathVariable Long id) {
        APIResponseDto apiResponseDto=restaurantServices.getrestaurant(id);
        return new ResponseEntity<>(apiResponseDto,HttpStatus.OK);
    }
}
