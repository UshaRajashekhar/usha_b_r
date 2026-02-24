package com.usha.core.opps.inheritence.association;

public class AggreagationEx {

	public static void main(String[] args) {
		
		Address address = new Address("Bangalore", "Karnataka");
		
		Employee emp= new Employee(111L, "eone", address); // exist class is Address class- with out employee class , address is available is called Aggregation.
		
		System.out.println("Employee Name :: "+emp.getName()+" city ::"+ emp.getAddress().getCity() +" State "+emp.getAddress().getState());
      
		//System.out.println(" city ::"+ address.getCity() +" State "+address.getState()); //weak relationship because with employee class we have exit class is available (Address)

	}

}
