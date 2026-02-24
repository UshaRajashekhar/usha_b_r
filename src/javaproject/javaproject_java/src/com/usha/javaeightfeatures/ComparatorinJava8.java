package com.usha.javaeightfeatures;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Person{
	private String name;
	private int  age;
	public Person(String name, int  age) {
		this.name=name;
		this.age=age;
		
	}
	@Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + "]";
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
}

public class ComparatorinJava8 {
	public static void main(String[] args) {
		List<Person> list=new ArrayList<>();
		list.add(new Person("usha",22));
		list.add(new Person("Akanksha",28));
		list.add(new Person("priya",18));
		list.add(new Person("shiva",40));

		Comparator<Person> p=(s1,s2)->s1.getName().compareTo(s2.getName());
	List<Person> result=list.stream().sorted((s1,s2)->s1.getName().compareTo(s2.getName())).collect(Collectors.toList());
		List<Person> sorted=list.stream().sorted(p.reversed()).collect(Collectors.toList());
		System.out.println(result);
		System.out.println("===reverse order ========");
		sorted.forEach(person->{
			System.out.println("Name "+person.getName()+" Age "+person.getAge());
		});
		System.out.println("====sorted order======");
	result.forEach(psort->{
		System.out.println(psort.getName()+" :: "+psort.getAge());
		});
		
		

	}
	
	
	

}
