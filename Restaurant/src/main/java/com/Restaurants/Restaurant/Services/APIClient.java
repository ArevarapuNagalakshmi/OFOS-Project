package com.Restaurants.Restaurant.Services;

import com.Restaurants.Restaurant.Dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "User", url = "http://localhost:1949/login/")

public interface APIClient {

    @GetMapping("{userCode}")
    UserDto getlogin(@PathVariable String userCode);
}

