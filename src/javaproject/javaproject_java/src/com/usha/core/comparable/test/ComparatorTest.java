package com.usha.core.comparable.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ComparatorTest {

	public static void main(String[] args) {

		Customer c1 = new Customer(111L, "Cherry", 22, "Bangalore");
		Customer c2 = new Customer(222L, "Apple", 18, "Tumkur");
		Customer c3 = new Customer(333L, "Banana", 42, "Baraguru");
		Customer c4 = new Customer(444L, "Gauva", 14, "Mysore");

		List<Customer> list = new ArrayList<>();

		list.add(c1);
		list.add(c2);
		list.add(c3);
		list.add(c4);
		
		Collections.sort(list, new CustomerSortingOrder());

		//how to convert List to array
		System.out.println("Sorted Based on Name");
		for(Customer c:list) {
			System.out.println("Customer id:: "+c.getCid() +"\t Customer Name :: "+c.getCname()+" age :: "+c.getCage()+" address :: "+c.getAddress());
		}
	Collections.sort(list, new CustomSort());
	System.out.println("Sorted Based on Age");
	for(Customer cobj:list) {
		System.out.println("Customer id:: "+cobj.getCid() +"\t Customer Name :: "+cobj.getCname()+" age :: "+cobj.getCage()+" address :: "+cobj.getAddress());
	}
		
	}

}
