package com.usha.javaeightfeatures;
interface LambdaExpression{
	void show(int a);
	
	default void dispaly() {
		System.out.println("default method in java ");
	}
	
}

class Myclass implements LambdaExpression{

	// don't want write dealt method impl here.
	@Override
	public void show(int a) {
		System.out.println("show() method in  Myclass ");
	}
	
	
}
public class Lambda {
	
	public static void main(String[] args) {
		LambdaExpression le=(v)->{
			System.out.println("Lambda Expression :: "+(v*v));
		};
		le.show(5);
		
		//calling default method
		
		Myclass myclassObj= new Myclass();
		
		myclassObj.dispaly();
		myclassObj.show(0);

		
	}

	
	}


