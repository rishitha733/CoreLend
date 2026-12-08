package com.corelend.customer_serivce.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.corelend.customer_serivce.dto.CustomerRequest;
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
	@PostMapping("/customers")
	public CustomerResponse createCustomer(@RequestBody CustomerRequest request) {
		
		return customerService.createCustomer(request);
		
	}
	@GetMapping("/customers/id")
	public CustomerResponse getCustomerById(@PathVariable Long id) {
		
		return customerService.getCustomerByID(id);
		
	}
	
	
	
}

