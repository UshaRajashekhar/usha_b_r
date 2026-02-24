package oops;
class Usha{
	String name;
	public Usha(String name) {
		this.name=name;
		System.out.println(name);
	}
}

public class ClassObject extends Object {

	public static void main(String[] args) {

		Object object=new Object();
		//object=new ClassObject();
		//object=new Person();
		Usha p=new Usha("usha");
		object=p;
		Usha p1=(Usha)object;
		Object obj=new Usha("Priya");
		obj=(Object)p;
		System.out.println(p);
		System.out.println(object);
		System.out.println(obj.hashCode());
		System.out.println(p.hashCode());
		System.out.println(obj.equals(p));
		System.out.println(obj.toString());
		System.out.println(obj instanceof Usha);





		
		
	}
	

}
