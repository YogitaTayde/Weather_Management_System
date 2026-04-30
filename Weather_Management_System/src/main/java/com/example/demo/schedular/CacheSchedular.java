package com.example.demo.schedular;

import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.demo.cache.Cache;

@Component
@EnableScheduling
public class CacheSchedular {
	
	@Autowired
	Cache cache;
	@Scheduled(fixedDelay = 20,initialDelay = 20,timeUnit = TimeUnit.SECONDS)
	public void run() {
	
		cache.clearCache();
		cache.fetchAllDataInCache();
	}

}
