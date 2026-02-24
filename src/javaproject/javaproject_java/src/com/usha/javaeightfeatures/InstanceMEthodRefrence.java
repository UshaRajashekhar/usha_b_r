package com.usha.javaeightfeatures;
interface InstanceMethod{
	void Method();
}

public class InstanceMEthodRefrence {
	void display() {
		System.out.println("Instance Method reference ");
	}

	
	public static void main(String[] args) {
		InstanceMEthodRefrence obj=new InstanceMEthodRefrence();
		InstanceMethod im=obj::display;
		im.Method();
	}

}
