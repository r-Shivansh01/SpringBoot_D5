package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Carcontroller {
	
	@GetMapping("/cart/getdata")
	public String getCar() {
		return "Car 1";
	}
}
