package oops;

interface Student{
	void display();
}
interface Class{
	void show();
}
class Test implements Student,Class{

	@Override
	public void show() {
		String Cname="B.E";
		System.out.println("she completed "+Cname);
		
		
	}

	@Override
	public void display() {
		String name="usha";
		int age=20;	
		System.out.println("Student name is "+name+ "and age is "+age);
	}
	
}

public class Interface {

	public static void main(String[] args) {

		Test test=new Test();
		test.display();
		test.show();
		Student student;//creating individual object
		student=new Test();
		student.display();
		
	}

}
