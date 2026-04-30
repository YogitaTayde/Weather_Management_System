package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.cache.Cache;
import com.example.demo.entity.Weather;
import com.example.demo.repository.WeatherRepository;

@Service 
public class WeatherService {
	
	@Autowired
WeatherRepository repository;
	@Autowired
	Cache cache;
	private Integer id;
	

	
public String saveWeatherDetails(Weather w) {
	repository.save(w);
	return "weather  details saved successfully";
}
public Weather   getWeatherDetails(int id) {
	if(cache.checkDataInCache(id))
			cache.getDataFromCache(id); 

Weather w =repository.findById(id).get();  
    cache.saveDataInCache(w);
    return w;
}
}

