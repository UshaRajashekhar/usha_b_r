package com.may.java.core.oops;

class Father{
	String fname;
	int fage;
	
	public Father(String fname, int fage){
		this.fname= fname;
		this.fage =fage;
		System.out.println("Super class Constructor object created.");
		
	}

	void showFather() {
		System.out.println("Father Name is : " + fname);
		System.out.println("Father age is : "+fage);
	}
}


 class Son extends Father{
	
	String sonName;
	int sonAge;
	
	public Son(String fName, int fAge, String sName, int sAge) {
		super(fName, fAge);
		this.sonName=sName;
		this.sonAge=sAge;
		System.out.println("Sub class Constructor object created.");
	}
	
	
	void showSon() {
		super.showFather();
		System.out.println("Son Name is : " + sonName);
		System.out.println("Son age is : "+sonAge);
	}
	

}

public class ConstructorArugmnetsEx {

	public static void main(String[] args) {
		
		// Inheritance
     Son sonobj= new Son("David", 30, "John", 10);
     sonobj.showSon();
      
     /*
      * Son son= new Son("SNRaju", 39, "Rutvik", 7);
     //  son.showFather();
       son.showSon();
       
       
       System.out.println("======================");
       //Polymorphism Poly means many morphism- Forms - one entity(object) is having many forms(different objects).
       Father fatherObj=null;
       
       fatherObj= new Son("Danu", 36, "Aryan", 5);
       fatherObj.showFather();
       //fatherObj.showSon();//CTE 
        * 
        * */
        
      
		
	}

}
