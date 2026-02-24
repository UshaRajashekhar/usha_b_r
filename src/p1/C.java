package p1;

public class C {
public void showC()
{
	A obj=new A();
	System.out.println("same package non subclass");
	System.out.println("default: "+obj.defaultvar);
	System.out.println("protected"+obj.protectvar);
	System.out.println("public: "+obj.publicvar);
}
}
