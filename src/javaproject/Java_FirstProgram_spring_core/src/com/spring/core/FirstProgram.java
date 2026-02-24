package com.spring.core;

public class FirstProgram {
	private int id;
	private String name;
	
	public FirstProgram(String name, int id) {
		super();
		this.name = name;
		this.id = id;
	}
																																																																																				
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "FirstProgram [id=" + id + ", name=" + name + "]";
	}
	
	public void show() {
		System.out.println("id=" + id + ", name=" + name  );
		
		
	}

}
