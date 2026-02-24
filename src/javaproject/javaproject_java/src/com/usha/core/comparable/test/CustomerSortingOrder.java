package com.usha.core.comparable.test;

import java.util.Comparator;

public class CustomerSortingOrder implements Comparator<Customer> {

	@Override
	public int compare(Customer c1, Customer c2) {
		
		return c1.getCname().compareTo(c2.getCname()); // based on String cname
		
	//return c1.getCage()- c2.getCage(); // int cage
	}
	

	

}
