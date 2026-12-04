package com.corelend.customer_serivce.dto;

public class CustomerResponse {
	private long id;
	private String name;
	private String email;
	
	public CustomerResponse()
	{
		
	}

	public CustomerResponse(long id, String name, String email) {
		
		this.id = id;
		this.name =name;
		this.email =email;
		// TODO Auto-generated constructor stub
		
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}
	
