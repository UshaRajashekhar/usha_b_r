package com.usha.java8practice;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employee3{
	String name;
	String department;
	
	public Employee3(String name, String department) {
		super();
		this.name = name;
		this.department = department;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", department=" + department + "]";
	}

	public String getName() {
		return name;
	}

	public String getDepartment() {
		return department;
	}
	
}
public class Groupingby {

	public static void main(String[] args) {
		List<Employee3> employees= Arrays.asList(
				 new Employee3("Nagaraju", "IT"),
				 new Employee3("Siri", "HR"),
				 new Employee3("Prathusha", "Account"),
				 new Employee3("Usha", "Admin"),
				 new Employee3("Ram", "IT"),
				 new Employee3("Mohan", "IT"),
				 new Employee3("Rutvik", "HR"),
				 new Employee3("Lasya", "Account"),
				 new Employee3("RagaSpandana", "Admin")
				);
		
		 Map<String, List<Employee3>>  groupByDepartment=employees.stream()
				 .collect(
						 Collectors.groupingBy(Employee3::getDepartment)
						 //Collectors.groupingBy(emp-> emp.getDepartment())
						 );
		 
		// System.out.println(groupByDepartment);
		 
		 groupByDepartment.forEach((dept, empList)->{
			 System.out.println(dept +" ->"+ empList.stream().map(Employee3::getName).collect(Collectors.joining(", ")));
		 });
		 

	}

}


