package com.Restaurants.Restaurant.Services;

import com.Restaurants.Restaurant.Dto.APIResponseDto;
import com.Restaurants.Restaurant.Dto.RestaurantDto;
import com.Restaurants.Restaurant.Dto.UserDto;
import com.Restaurants.Restaurant.Entity.Restaurants;
import com.Restaurants.Restaurant.Repository.RestaurantRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class RestaurantServices {
    @Autowired
    private RestaurantRepo restaurantRepo;
//    @Autowired
//    private RestTemplate restTemplate;
//    @Autowired
//    private WebClient webClient;
    @Autowired
    private APIClient apiClient;

    public RestaurantDto saveRestaurant(RestaurantDto restaurantDto){
        Restaurants restaurants=new Restaurants(
                restaurantDto.getId(),
                restaurantDto.getName(),
                restaurantDto.getEmail(),
                restaurantDto.getPhone(),
                restaurantDto.getAddress(),
                restaurantDto.getCity(),
                restaurantDto.getState(),
                restaurantDto.getZipcode(),
                restaurantDto.getUserCode(),
                restaurantDto.getRestaurantCode()
        );
        Restaurants restaurants1=restaurantRepo.save(restaurants);
        RestaurantDto restaurantDto1=new RestaurantDto(
                restaurants1.getId(),
                restaurants1.getName(),
                restaurants1.getEmail(),
                restaurants1.getPhone(),
                restaurants1.getAddress(),
                restaurants1.getCity(),
                restaurants1.getState(),
                restaurants1.getZipcode(),
                restaurants1.getUserCode(),
                restaurants1.getRestaurantCode()
        );
        return restaurantDto1;
    }

    public APIResponseDto getrestaurant(Long id){
        Restaurants restaurants=restaurantRepo.findByid(id);

//        ResponseEntity<UserDto> responseEntity=restTemplate.getForEntity("http://localhost:1949/login/"+restaurants.getUserCode(),UserDto.class);
//        UserDto userDto=responseEntity.getBody();

//        UserDto userDto=webClient.get()
//                .uri("http://localhost:1949/login/"+restaurants.getUserCode())
//                .retrieve()
//                .bodyToMono(UserDto.class)
//                .block();
        UserDto userDto=apiClient.getlogin(restaurants.getUserCode());


        RestaurantDto restaurantDto=new RestaurantDto(
                restaurants.getId(),
                restaurants.getName(),
                restaurants.getEmail(),
                restaurants.getPhone(),
                restaurants.getAddress(),
                restaurants.getCity(),
                restaurants.getState(),
                restaurants.getZipcode(),
                restaurants.getUserCode(),
                restaurants.getRestaurantCode()
        );
        APIResponseDto apiResponseDto=new APIResponseDto();
        apiResponseDto.setRestaurantDto(restaurantDto);
        apiResponseDto.setUserDto(userDto);
        return apiResponseDto;
    }
}
