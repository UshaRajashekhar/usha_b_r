package com.usha.core.comparable.test;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Product  implements Comparable<Product>{
	int pnum;
	int pid;
	String pname;
	
	public Product(int pnum,int pid,String pname) {
		this.pnum=pnum;
		this.pid=pid;
		this.pname=pname;
	}
	public int getpnum() {
		return pnum;
		
	}
	public int getpid() {
		return pid;
	}
	public String getpname() {
		return pname;
	}
	


	@Override
	/*public int compareTo(Product o) {
		if(this.pid==o.getpid()) {
		return 0;
		}else if(this.pid>o.getpid()){
			return 1;
		}else {
			return -1;
		}
		
	}*/
	public int compareTo(Product prod) {
		return this.pname.compareTo(prod.pname);
		
	}
	
	
	@Override
	public String toString() {
		return "Product [pnum=" + pnum + ", pid=" + pid + ", pname=" + pname + "]";
	}
	public static void main(String[] args) throws IOException {
		Product p=new Product(111,1,"phone");
		Product p1=new Product(222,10,"Watch");
		Product p2=new Product(555,2,"Cycle");
		Product p3=new Product(135,5,"Car");
		List<Product>list=new ArrayList<>();
		list.add(p);
		list.add(p1);
		list.add(p2);
		list.add(p3);
		
		FileOutputStream fos= new FileOutputStream("C:/Users/usha/Desktop/Java/file_DB/product.txt");
		Collections.sort(list);
		try(fos){
		for(Product pobj:list) {
			fos.write(pobj.toString().getBytes());
			
			System.out.println("file is write successfully.");
			//System.out.println("product id::"+pobj.getpid()+"\t"+"product number::"+pobj.getpnum()+"\t"+"product name::"+pobj.getpname());
		}
		
		}catch (Exception e) {
			System.err.println(e);
		}
		
		

	}


}
