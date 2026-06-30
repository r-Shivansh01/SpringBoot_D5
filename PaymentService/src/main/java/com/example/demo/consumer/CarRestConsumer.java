package com.example.demo.consumer;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class CarRestConsumer {
	@Autowired
	private DiscoveryClient discoveryClient;
	
	public String getcarData() {
//		Finds CarService instance from Eureka
		List<ServiceInstance> instance = discoveryClient.getInstances("CarService");
		if(instance==null || instance.isEmpty()) {
			return "Car Service not available"; 
		}
//		Pick first available instance
		ServiceInstance instances = instance.get(0);
//		Create url to call cart service
		String url = instances.getUri() +  "/cart/getdata";
		RestTemplate restTemplate = new RestTemplate();
		return restTemplate.getForObject(url, String.class);
		
	}
	
}
