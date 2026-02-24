package practice;

public class ConstEx {
	int age;
	String name;
	String place;
	public ConstEx() {//Default 
		age=20;
		name="usha";
		System.out.println("name is "+name+"age is "+age);
	}
	public ConstEx(int a,String p,String n) {//parameter 
		age=a;
		place=p;
		name=n;
		System.out.println(age+"\n"+name+"\n"+place);
	}

	public static void main(String[] args) {

		new ConstEx();
		new ConstEx(20,"usha","Banglore");
		
	}

}
