package com.usha.java8practice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class EmployeeDetails{
	String name;
	int id;
	String company;
	public EmployeeDetails(String name, int id, String company) {
		super();
		this.name = name;
		this.id = id;
		this.company = company;
	}
	
	public String getName() {
		return name;
	}
	public int getId() {
		return id;
	}
	public String getCompany() {
		return company;
	}

	@Override
	public String toString() {
		return "EmployeeDetails [name=" + name + ", id=" + id + ", company=" + company + "]";
	}
	

}
public class EmployeeGrouping {
	public static void main(String[] args) {
		List<EmployeeDetails> emp= new ArrayList<>();
		emp.add(new EmployeeDetails("Usha",111,"Google"));
		emp.add(new EmployeeDetails("Priya",222,"Microsoft"));
		emp.add(new EmployeeDetails("Varsha",333,"Google"));
		emp.add(new EmployeeDetails("Isha",444,"Microsoft"));
		
		Map<String, Map<Integer, List<EmployeeDetails>>>  result11=emp.stream().collect(Collectors.groupingByConcurrent(EmployeeDetails::getCompany, Collectors.groupingBy(EmployeeDetails::getId)));
		
		System.out.println(result11);
		
		/*
		 * result11.forEach( (company, employeeMap ) ->{ System.out.println(company
		 * +"->"+ employeeMap.entrySet().forEach(null emp-> emp.getKey())
		 * 
		 * }); });
		 */
		Map<String,  List<EmployeeDetails>> result=emp.stream().collect(Collectors.groupingByConcurrent(EmployeeDetails::getCompany));
		
		result.forEach((com,empList)->{
			 System.out.println(com +" ->"+"name::"+ empList.stream().map(EmployeeDetails::getName). collect(Collectors.joining(", ")));
			
		});
		
		Map<String, List<EmployeeDetails>> result1 =
		        emp.stream()
		           .collect(Collectors.groupingBy(EmployeeDetails::getCompany));

		result1.forEach((company, empList) -> {
		    System.out.println("Company: " + company);
		    empList.forEach(e ->
		        System.out.println(
		            "  ID: " + e.getId() +
		            ", Name: " + e.getName() +
		            ", Company: " + e.getCompany()
		        )
		    );
		});


	}
	
}
