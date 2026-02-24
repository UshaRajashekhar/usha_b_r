package com.usha.core.comparable.test;

public class Customer {
	 private Long cid;
	 private String cname;
	 
	 private int cage;
	 private String address;
	 
	 public Customer(Long cid, String cname, int cage, String address) {
		 this.cid=cid;
		 this.cname=cname;
		 this.cage=cage;
		 this.address=address;
	 }

	 public Long getCid() {
		 return cid;
	 }

	 public String getCname() {
		 return cname;
	 }

	 public int getCage() {
		 return cage;
	 }

	 public String getAddress() {
		 return address;
	 }
	 


}
