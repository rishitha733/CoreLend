package com.corelend.customer_serivce.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.corelend.customer_serivce.dto.HelloResponse;

@RestController
public class HelloController {

	@GetMapping("/hello")
	public HelloResponse hello()
	{
		HelloResponse response = new HelloResponse();
		response.setMessage("Hello CoreLend!!");
		response.setStatus("Success");
		//return new HelloResponse("Hello CoreLend!","Success");
		return response;
	}
}
