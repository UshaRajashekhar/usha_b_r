package com.usha.core.opps.inheritence.association;

public class Employee {
	
	private Long empId;
	private String name;
	
	//existing class 
  private Address address; // HAS_A relationship - relationship between Objects(one or more Objects). is called associations.
  // How to Association? 
  // we can achieve 2 ways using Aggregation(loosely coupled-weak relationship) and composition(Strong relationship-tightly coupled). both are achieving the associations.
  
  public Employee(Long empId, String name, Address address) {
	  this.empId=empId;
	  this.name=name;
	  this.address=address;
			  
  }

  public Long getEmpId() {
	return empId;
  }

  public String getName() {
	return name;
  }

  public Address getAddress() {
	return address;
  }

  @Override
  public String toString() {
	return "Employee [empId=" + empId + ", name=" + name + ", address=" + address + "]";
  }
  
  
  

}
