package setinterface;

public class Student implements Comparable<Student>{
	
	private int sid;
	private String name;
	private int age;
	
	public Student(int sid, String name, int age) {
		this.sid=sid;
		this.name=name;
		this.age=age;
	}
	
	

	public int getSid() {
		return sid;
	}



	public String getName() {
		return name;
	}



	public int getAge() {
		return age;
	}


	@Override
	public int compareTo(Student s) {
	    return this.name.compareTo(s.name);
	}

	/*
	 public int compareTo1(Student s) 
	 { if(this.age<s.getAge()) 
	 { return -1; 
	 }else if(this.age>s.getAge()) 
	 { return 1; 
	 }else 
	 { return 0; } }
	 */
	 

	

}
