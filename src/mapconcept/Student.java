package mapconcept;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Student implements Comparable<Student> {
	int age;
	String name;
	
	public Student(int age,String name) {
		this.age=age;
		this.name=name;
	}

	public int getAge() {
		return age;
	}

	public String getName() {
		return name;
	}

	public static void main(String[] args) {
		
		List<Student>list=new ArrayList<>();
		list.add(new Student(22,"Usha") );
		list.add(new Student(21,"Asha") );
		list.add(new Student(18,"Priya") );
		Collections.sort(list);
		for(Student s:list) {
			System.out.println("Age :"+s.getAge()+"\t"+"Name "+s.getName());
		}


	}

	
	public int compareTo(Student s) {
		//return this.age-s.age;
		return -this.name.compareTo(s.name);//reverse order
		//return this.name.compareTo(s.name);
		
	}

}

