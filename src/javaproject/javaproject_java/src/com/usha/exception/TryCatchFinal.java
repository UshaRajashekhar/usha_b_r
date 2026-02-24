package com.usha.exception;

public class TryCatchFinal {

	public static void main(String[] args) {
		try {
			int a[]=new int[2];
			a[0]=10;
			a[1]=20;
			a[2]=30;
			for(int i=0;i<a.length;i++) {
				
				System.out.println(a[i]);
				
			}
			
		}catch(Exception e) {
			e.printStackTrace();
			
		}finally {
			System.out.println("finally block ");
		}
	}

}
