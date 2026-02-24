package javaa;
import java.util.Scanner;
class Student{

String usn, name, branch , phone;
double percentage;
/*Student()
{
	usn="";
	name="";
	branch="";
	phone="";
	percentage=0;
	
}
*/
Student(String usn,String name, String branch, String phone, double percentage)
{
	this.usn=usn;
	this.name=name;
	this.branch=branch;
	this.phone=phone;
	this.percentage=percentage;
}
void display()
{
	System.out.println("\n usn "+usn +"\n name :"+name+"\n branch : "+branch+"\n phone :"+phone+"\n percentage : "+percentage);
}
void update(double newpercentage)
{
	this.percentage=newpercentage;
}
void update(String newphone, double newpercentage)
{
	this.phone=newphone;
	this.percentage=newpercentage;
}
}

public class StudentRecord {
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter student records");
		int n=sc.nextInt();
		sc.nextLine();
		Student[]students=new Student[n];
		for(int i=0;i<n;i++)
		{
			System.out.println("enter student details"+(i+1));
			System.out.println("usn");
			String usn=sc.nextLine();
			System.out.println("name");
			String name=sc.nextLine();
			System.out.println("branch");
			String branch=sc.nextLine();
			
			System.out.println("phone");
			String phone=sc.nextLine();
			System.out.println("percentage");
			double percentage=sc.nextDouble();
			sc.nextLine();
			students[i]=new Student(usn,name,branch,phone,percentage);
			

		}
		System.out.println("\n ---students");
		for (Student s: students)
		{
			s.display();
			
		}
		System.out.println("updating student value ");
		students[0].update(95.3);
		students[0].update("89789789",95.3);
		students[0].display();
	}
		// TODO Auto-generated method stub

	}


