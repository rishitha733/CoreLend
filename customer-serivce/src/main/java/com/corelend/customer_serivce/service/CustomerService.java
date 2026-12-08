package com.corelend.customer_serivce.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.corelend.customer_serivce.dto.CustomerRequest;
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
	public CustomerResponse createCustomer(CustomerRequest request) {
		
		Customer customer = new Customer();
		
		customer.setName(request.getName());
		customer.setEmail(request.getEmail());
		customer.setPhone(request.getPhone());
		customer.setPan(request.getPan());
		customer.setCreated_At(LocalDateTime.now());
		
		Customer savedCustomer = customerRepository.save(customer);
		return new CustomerResponse(
				savedCustomer.getId(),
				savedCustomer.getName(),
				savedCustomer.getEmail());			
	}
	public CustomerResponse getCustomerByID(Long id) {
		
		Customer customer = customerRepository.findById(id).orElseThrow();
			
		return new CustomerResponse(
				customer.getId(),
				customer.getName(),
				customer.getEmail());
		
	}
}


