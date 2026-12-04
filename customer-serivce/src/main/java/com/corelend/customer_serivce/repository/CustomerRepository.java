package com.corelend.customer_serivce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.corelend.customer_serivce.entity.Customer;

public interface CustomerRepository extends JpaRepository<Customer,Long> {

}
