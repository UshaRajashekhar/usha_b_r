package com.spring.core;

public class SpringEmployeeClass {
	int  eid;
	String ename;
	String eaddress;
	public SpringEmployeeClass(int eid, String ename, String eaddress) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.eaddress = eaddress;
	}
	
	public SpringEmployeeClass() {}
	public int getEid() {
		return eid;
	}
	public String getEname() {
		return ename;
	}
	public String getEaddress() {
		return eaddress;
	}
	
	public void setEid(int eid) {
		this.eid = eid;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public void setEaddress(String eaddress) {
		this.eaddress = eaddress;
	}
	@Override
	public String toString() {
		return "SpringEmployeeClass [eid=" + eid + ", ename=" + ename + ", eaddress=" + eaddress + "]";
	}
	public void dsiplay() {
		System.out.println("eid = "+eid+" ename =  "+ename+" eaddress = "+eaddress);
	}

}
