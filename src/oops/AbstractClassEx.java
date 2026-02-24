package oops;

public  abstract class AbstractClassEx {
	
public abstract void dsiplay();


	
	public static void main(String[] args) {
	Person p=new Person();
	p.dsiplay();
	p.talk();
	
	Man m=new Man();
	m.dsiplay();
	
		
		
		

	}
	
}
class Person extends AbstractClassEx{

	@Override
	public void dsiplay() {
 		System.out.println("person class");
	}
	void talk() {
 		System.out.println("person can talk");

	}
	
	
}
class Man extends  AbstractClassEx{

	@Override
	public void dsiplay() {
 		System.out.println("man extends to abstract class");

	}

	
	
}
	


