package javaproject;

public class Constructor {
	String Mname;
	String heroname;
	String heroinname;
	int a;
	String s;
	public void display(){//default constructor
		System.out.println(Mname+"-"+heroname+"-"+heroinname);

	}
	
	public Constructor(int ab,String st) {//parameterized  constructor
		a=ab;
		 s=st;
	}
	void show() {
		System.out.println(a+"-"+s);

	}

	public static void main(String[] args) {
		Constructor constructor=new Constructor(10,"usha");
		constructor.Mname="Aptamitra";
		constructor.heroinname="Soundarya";
		constructor.heroname="Vishnuvardan & Ramesh";
		constructor.display();
		
		constructor.show();
		
		
	}

}
