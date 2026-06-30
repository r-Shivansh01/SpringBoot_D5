package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.consumer.BankConsumer;

@RestController
public class BankController {

	@Autowired
	BankConsumer bankConsumer;
	
	@GetMapping("/getbankdata")
	public String getdata() {
		return bankConsumer.getbank();
	}
}
