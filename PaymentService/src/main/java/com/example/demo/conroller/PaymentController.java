package com.example.demo.conroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.consumer.CarRestConsumer;


@RestController
public class PaymentController {

	@Autowired
	private CarRestConsumer consumer;
	@GetMapping("/getpayment")
	public String getPaymentData() {
		return "From Payment Service: "+consumer.getcarData();
	}
}
