package javaproject;

public class JumpStatement {
	
	public int show(int a,int b) {//this is instance method need to create obj for class you can call
		return a+b ;
	
	}
	
	public static void display() {//this static method you can directly call this method using method name in main method.
		System.out.println("hello"+"\n"+"you are learnin JAVA");	
	}
	
	public static void main(String[] args) {
		display();//static method
		System.out.println("=====break=====");
		for(int i=0;i<=10;i++) {
			if(i==5)break;//in this condition it will execute 1 to 4 after value will  not execute  bcz  we add  break when i value = to 5
			System.out.println(i);
			
		}
		display();
		System.out.println("=====continue=====");
		for(int j=1;j<=10;j++) {
			if(j<4)continue;//it executes from 4 to 10.
			System.out.println(j);

		}
		System.out.println("=====return type=====");
		JumpStatement obj=new JumpStatement();//instance method 
		
		System.out.println(obj.show(10,20));
		
		
		
		
	}

}
