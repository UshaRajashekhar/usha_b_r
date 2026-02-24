package practice;

public class MethodEx2 {
	int display(int a,int b,int c) {
		if(a>b&&a>c) {
			System.out.println(a+" a is greatter");
			return a;
		}else if(b>a&&b>c) {
			System.out.println(b+"  b is greatter");
			return b;

		}else {
			System.out.println(c+" c is greatter");
			return c;
		}
		
	}

	public static void main(String[] args) {
		MethodEx2 methodEx2=new MethodEx2();
		methodEx2.display(1000, 150, 550);
		
	}

}
