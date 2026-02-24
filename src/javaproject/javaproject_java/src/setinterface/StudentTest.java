package setinterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class StudentTest {

	public static void main(String[] args) {
		Student s1=new Student(100,"usha",22);
		Student s2=new Student(200,"priya",22);
		Student s3=new Student(300,"shyamala",45);
		Student s4=new Student(400,"lasya",11);
		List<Student> list=new ArrayList<>();
		list.add(s1);
		list.add(s2);
		list.add(s3);
		list.add(s4);
		
		
		System.out.println("orginal list :: "+list);
		

		for(Student s:list) {
			System.out.println("student id ::"+s.getSid()+"\t"+"student name::"+s.getName()+"\t"+"student age::"+s.getAge());
		}
		
		Collections.sort(list);
		
		System.out.println("after sorting order based on age comparable ");
		
		for(Student s:list) {
			System.out.println("student id ::"+s.getSid()+"\t"+"student name::"+s.getName()+"\t"+"student age::"+s.getAge());
		}
		
		
	}

}
