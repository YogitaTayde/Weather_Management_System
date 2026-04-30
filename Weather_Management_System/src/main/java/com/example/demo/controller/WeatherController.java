package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Weather;
import com.example.demo.service.WeatherService;

@RestController
public class WeatherController {
	@Autowired
    WeatherService  weatherService;  
	public ResponseEntity	saveWeatherdetails(Weather w ) {
		
		weatherService.saveWeatherDetails(w);
		return new ResponseEntity<>("weather saved successfully", HttpStatus.OK);  
				}
	public ResponseEntity getWeather(int id){
		return new ResponseEntity(weatherService.getWeatherDetails(id), HttpStatus.OK);
	}
}
