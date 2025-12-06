package com.flmfoods.controller;

import org.springframework.web.bind.annotation.RestController;

import com.flmfoods.dto.RestaurantCreationResponse;
import com.flmfoods.dto.RestaurantRequestDto;
import com.flmfoods.service.RestaurantService;

@RestController
public class RestaurantController {
 private final RestaurantService restaurantService;
 public RestaurantController(RestaurantService restaurantService) {
	 this.restaurantService =restaurantService;
 }
  public RestaurantCreationResponse addRestaurant(RestaurantRequestDto restaurantRequestDto) {
	return null;
	  
  }
 
}
