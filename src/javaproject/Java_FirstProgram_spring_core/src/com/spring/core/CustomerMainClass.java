package com.spring.core;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class CustomerMainClass {
	//@Autowired
	//private Customer customer;
	
	@Autowired
	@Qualifier("getDelivary1")
	private DelivaryAddress address;
	
	
	@Autowired
	@Qualifier("c")
	private Customer c;
	
	public Customer getCustomer() {
		//return customer;
		return c;
	}
	public void setCustomer(Customer customer) {
		//this.customer = customer;
		this.c=c;
	}
	public DelivaryAddress getAddress() {
		return address;
	}

	/*
	 * public void setAddress(DelivaryAddress address) { this.address = address; }
	 */
	@Override
	public String toString() {
		return "CustomerMainClass [customer=" + c + ", address=" + address + "]";
	}
	

}
