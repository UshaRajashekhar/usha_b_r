package Stringclass.com.core.program;

public class LeapYearCheck {
	
static void leap(int a) {
	if((a%4==0&&a%100!=0)||(a%400==0)){
		System.out.println(a+"is leap year");
	}else {
		System.out.println(a+"is not leap year");
	}
}
	public static void main(String[] args) {
		LeapYearCheck.leap(2000);
		
	}

}
