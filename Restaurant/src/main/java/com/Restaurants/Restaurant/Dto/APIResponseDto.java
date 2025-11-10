package com.Restaurants.Restaurant.Dto;

import org.springframework.beans.factory.annotation.Autowired;

public class APIResponseDto {
private UserDto userDto;
private RestaurantDto restaurantDto;

    public APIResponseDto(UserDto userDto, RestaurantDto restaurantDto) {
        this.userDto = userDto;
        this.restaurantDto = restaurantDto;
    }

    public APIResponseDto() {
    }

    public UserDto getUserDto() {
        return userDto;
    }

    public void setUserDto(UserDto userDto) {
        this.userDto = userDto;
    }

    public RestaurantDto getRestaurantDto() {
        return restaurantDto;
    }

    public void setRestaurantDto(RestaurantDto restaurantDto) {
        this.restaurantDto = restaurantDto;
    }
}
