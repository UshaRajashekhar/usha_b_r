package p1;

public class A {
private int privatevar=10;
protected int protectvar=90;
int defaultvar=56;
public int publicvar =13;
public void showA()
{
	System.out.println("class a variables");
	System.out.println("private: "+privatevar);
	System.out.println("protected: "+protectvar);
	System.out.println("default: "+defaultvar);
	System.out.println("public: "+publicvar);
}
}
