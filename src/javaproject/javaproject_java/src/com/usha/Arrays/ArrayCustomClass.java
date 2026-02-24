package com.usha.Arrays;

import java.util.Arrays;

class Employee{
	String name;
	int eid;
	public Employee(String name, int eid) {
		super();
		this.name = name;
		this.eid = eid;
	}
	public String getName() {
		return name;
	}
	public int getEid() {
		return eid;
	}
	@Override
	public String toString() {
		return "Employee [name=" + name + ", eid=" + eid + "]";
	}
	
}

public class ArrayCustomClass {
	public static void main(String[] args) {
		Employee emp[]= new Employee[2];
		//String name=null;
		//int eid=0;
			Employee s1=new Employee("usha",4);
			Employee s2= new Employee("priya",5);

			emp[0]=s1;
			emp[1]=s2;
			//using java 8
Arrays.stream(emp).forEach(e->{
	System.out.println(e.name+"::"+e.eid);
});
		System.out.println(Arrays.toString(emp));
		for(Employee e:emp) {
			System.out.println(e);
		}
	
		
	}

}
