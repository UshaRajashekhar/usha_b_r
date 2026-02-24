package com.usha.core.comparable.test;

public class Product1 {
	
	private int pid;
	private String productName;
	private float productPrice;
	
	public Product1(int pid, String productName, float productPrice) {
		
		this.pid=pid;
		this.productName=productName;
		this.productPrice=productPrice;
	}

	public int getPid() {
		return pid;
	}

	public String getProductName() {
		return productName;
	}

	public float getProductPrice() {
		return productPrice;
	}

	@Override
	public String toString() {
		return " pid=" + pid + ", productName=" + productName + ", productPrice=" + productPrice + "";
	}
	
	

}
