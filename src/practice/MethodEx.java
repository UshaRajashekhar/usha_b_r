package practice;

public class MethodEx {
	
	public void display(String name,int age) {//Method with passing a parameter is called formal parameter/argument here return type is void it returns nothing
		System.out.println("name : "+name+"\t age : "+age);
		
	}
public	int  show(int a,int b) {//here we using int as return type it will return addition of  two parameter
	System.out.println(a+b);//here printing values inside instance  method
	return a+b;//here we can't return multiple values from return statement
	
}
public int greatter(int a,int b) {//here we Can write multiple return statements in method
	// based conditionally given to return type method.
	if(a>b) {
		return a;
	}else {
		return b;
	}
}

	public static void main(String[] args) {
		MethodEx obj=new MethodEx();
		obj.display("usha",22 );//calling instance method
		obj.show(10, 50);
		obj.greatter(50, 45);//here this values returns to the method but can not print inside instance method bcz here ew just passing a values 

		System.out.println(obj.greatter(50, 45)+" is greatter");//calling and printing inside the main method
	}

}
