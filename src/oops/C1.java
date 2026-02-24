package oops;

public class C1 {
private String name;
private int age;
private String address;

public void display() {
	System.out.println("my name is "+name+" and my age is "+age+" im from "+address);
}
	
	
	
	public void setName(String name) {
		this.name = name;
	}
	public String getName() {
		return name;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getAge() {
		return age;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
	public String getAddress() {
		return address;
	}
	
	
	public static void main(String[] args) {
		C1 obj=new C1();
		obj.name="usha";
		obj.age=22;
		obj.address="baraguru";
		obj.display();
		System.out.println(obj.getAge());
		System.out.println(obj.getAddress());

		}

}
