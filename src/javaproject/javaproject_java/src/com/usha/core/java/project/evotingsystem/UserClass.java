package com.usha.core.java.project.evotingsystem;

public class UserClass {
	private String username;
	private String password;
	private boolean hasvoted;
	
	public UserClass(String uname,String password) {
		this.username=username;
		this.password=password;
		this.hasvoted=false;
		
	}

	public String getUsername() {
		return username;
	}

	

	public String getPassword() {
		return password;
	}

	

	public boolean Hasvoted() {
		return hasvoted;
	}

	public void setvoted(boolean hasvoted) {
		this.hasvoted = hasvoted;
	}
	

}
