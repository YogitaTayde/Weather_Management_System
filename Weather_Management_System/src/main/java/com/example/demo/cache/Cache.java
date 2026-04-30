package com.example.demo.cache;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.demo.entity.Weather;
import com.example.demo.repository.WeatherRepository;

import jakarta.annotation.PostConstruct;
@Component
public class Cache {	
	@Autowired
	WeatherRepository repository;
	
	Map<Integer,Weather > m= new  HashMap<>();	
	
	public void saveDataInCache(Weather w) {
		m.put( w.getId(),w);
	}
	public void getDataFromCache(int id) {
		
		m.get(id);
		
	}
	@PostConstruct
	public void fetchAllDataInCache() {
List<Weather> ll=		repository.findAll();
for(Weather w:ll) {
	m.put (w.getId(),w );
}
		
	}
public boolean checkDataInCache(int id) {
	return m.containsKey(id);
}
 public void clearCache() {
	 m.clear();
 }
}
