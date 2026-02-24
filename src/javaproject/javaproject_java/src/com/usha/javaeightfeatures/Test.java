package com.usha.javaeightfeatures;

interface myfunction{
	
	void show(int age,String name) ;
}
public class Test {

	public static void main(String[] args) {
		myfunction m=(int age,String name)->{
			System.out.println("name ::"+name+"age ::"+age);
		};
			
		m.show(22, "usha");

	}

}
