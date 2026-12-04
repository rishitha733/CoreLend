package com.corelend.customer_serivce.service;

import org.springframework.stereotype.Service;

import com.corelend.customer_serivce.dto.CustomerResponse;
import com.corelend.customer_serivce.entity.Customer;
import com.corelend.customer_serivce.repository.CustomerRepository;

@Service

public class CustomerService {
	

	private final CustomerRepository customerRepository;
	
	public CustomerService(CustomerRepository customerRepository) {
		this.customerRepository = customerRepository;
	}

	public  CustomerResponse getCustomer() {
		
		Customer customer = customerRepository.findAll().get(0);
		
		return new CustomerResponse(
				customer.getId(),
				customer.getName(),
				customer.getEmail()
				);
				
		
	}
}


