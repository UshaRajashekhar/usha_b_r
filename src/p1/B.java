package p1;

public class B extends A {
public void showB()
{
	System.out.println("same package but subclass");
	System.out.println("default"+defaultvar);
	System.out.println("public: "+publicvar);
	System.out.println("protected: "+protectvar);
}
}
