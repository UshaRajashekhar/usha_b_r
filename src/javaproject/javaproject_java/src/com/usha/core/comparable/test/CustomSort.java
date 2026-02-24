package com.usha.core.comparable.test;

import java.util.Comparator;

public class CustomSort implements Comparator<Customer> {

	@Override
	public int compare(Customer obj, Customer  o) {
		return obj.getCage()-o.getCage() ;
	}

}
