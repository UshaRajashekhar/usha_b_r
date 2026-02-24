package string;


public class StringBufferEx {

	public static void main(String[] args) {

		String str="usha";
		String str1="usha";
		System.out.println("VALUE IS TRUE WHEN THE CONTENT OF THE TWO STRING IS SAME ");
		System.out.println("both string values are stored in in (string constant pool)"+(str==str1));
		System.out.println("both string values are stored in in (string constant pool)"+str.equals(str1));
		String s1=new String("priya");
		System.out.println(str==s1);//here s1 is string object and o/p will be false both are different 
		System.out.println(str.equals(s1));
		String s2=new String("priya");
		System.out.println("String object stored in heap memory "+(s1==s2)); 
		System.out.println(s1.equals(s2));
		String ss=new String("usha");
		System.out.println(str==ss);
		System.out.println(str.equals(ss));
		String s3=ss.intern();
		System.out.println("inter() used for converting string object to string litrel ::"+(s3==str));
		

		
		
	}

}
