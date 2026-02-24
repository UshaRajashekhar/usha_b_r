package javaproject;



public class ABC {
	String name="usha";
	int age=22;
	static String s="ushabr";
	public void show(int a,String n) {
		age=a;
		name=n;
		System.out.println(name +"\t"+ age);

	}
	public static void display() {
		System.out.println(s);
	}
	

	public static void main(String[] args) {
	

		ABC obj=new ABC();
		obj.show(22,"usha");
		ABC.display();
		int i=1;
		
		for(i=1;i<=5;i++){
			System.out.print("*");

			
		}
			
			
		}
		
		
	}


