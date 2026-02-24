package javaproject;

public class InstanceOperator {

	public static void main(String[] args) {

		InstanceOperator obj=new InstanceOperator();
		Object obj1=new InstanceOperator();
		System.out.println(obj instanceof  InstanceOperator);
		
		System.out.println(obj instanceof  Object);
		System.out.println(obj1 instanceof  InstanceOperator);
		Object obj2= new String();
		System.out.println(obj2  instanceof  String);


	}

}
