package com.example.demo.consumer;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class BankConsumer {

	@Autowired
	DiscoveryClient discoveryClient;
	
	public String getbank() {
		List<ServiceInstance> instance = discoveryClient.getInstances("PaymentService");
		if(instance==null || instance.isEmpty()) {
			return "Payment Not Done"; 
		}
		ServiceInstance instances = instance.get(0);
//		Create url to call cart service
		String url = instances.getUri() +  "/getpayment";
		RestTemplate restTemplate = new RestTemplate();
		return restTemplate.getForObject(url, String.class);
	}
}
