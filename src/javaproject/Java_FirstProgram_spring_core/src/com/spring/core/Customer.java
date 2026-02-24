package com.spring.core;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Customer {
	private int customer_id;
	private String customer_name;
	
@Autowired
@Qualifier("getDelivary")
	private DelivaryAddress address;
	
	public int getCustomer_id() {
		return customer_id;
	}
	public void setCustomer_id(int customer_id) {
		this.customer_id = customer_id;
	}
	public String getCustomer_name() {
		return customer_name;
	}
	public void setCustomer_name(String customer_name) {
		this.customer_name = customer_name;
	}
	public DelivaryAddress getAddress() {
		return address;
	}

	
	/*
	 * public void setAddress(DelivaryAddress address) { this.address = address; }
	 */
	 
	@Override
	public String toString() {
		return "Customer [customer_id=" + customer_id + ", customer_name=" + customer_name + ", address=" + address
				+ "]";
	}
	

}
