package javaproject;



public class Bitwise {

	public static void main(String[] args) {
		
	
System.out.println("=======Right Shift======");
//here it takes the 2  power of right side value and divides with left side value
System.out.println(10>>2);// 2*2=4 ,10/4=2;
System.out.println(25>>5);//2^5=32=25/32=0.78 it takes only integer answer is 0.
System.out.println(40>>4);//40/16=2.5=2
System.out.println(40>>>4);//40/16=2.5=2

System.out.println("=========Left Shift=========");
//here it takes the 2 power of right side value and multiply  with left side value
System.out.println(10<<2);	//4,10*4=40;
System.out.println(30<<3);//8*30=240;
System.out.println(40<<4);//40*16=640.




		
	}

}
