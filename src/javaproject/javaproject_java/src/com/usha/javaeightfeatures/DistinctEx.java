package com.usha.javaeightfeatures;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

class Student {
	String name;
	int age;

	public Student(String name, int age) {
		this.name = name;
		this.age = age;

	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + "]";
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setAge(int age) {
		this.age = age;
	}
//hashing technique in java we can using equals() and hashcode() methods

	@Override
	public int hashCode() {
		return Objects.hash(age, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return age == other.age && Objects.equals(name, other.name);
	}
}

public class DistinctEx {
	public static void main(String[] args) {
		Student std[] = new Student[2];
		std[0] = new Student("usha", 22);
		std[1] = new Student("usha", 22);
		List<Student> list = Arrays.asList(std).stream().distinct().collect(Collectors.toList());
		// System.out.println(list);
		list.forEach(s -> {
			System.out.println(s.getName() + "\t" + s.getAge());
		});
		List<Student> list1 = Arrays.asList(std);
		list1.stream().collect(Collectors.toList());
		list1.forEach(s1 -> {
			System.out.println(s1.getName() + ":" + s1.getAge());
		});
	}

}
