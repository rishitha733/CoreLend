package com.corelend.customer_serivce.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.corelend.customer_serivce.dto.CustomerResponse;
import com.corelend.customer_serivce.service.CustomerService;

@RestController
public class CustomerController {
	
	private final CustomerService customerService;
	public CustomerController(CustomerService customerService)
	{
		this.customerService = customerService;
	}
	
	
	
	@GetMapping("/customers")
	public CustomerResponse getCustomer() {
		return customerService.getCustomer();
	
}
}

