package com.usha.core.opps.inheritence.association;

public class Car {
	
	private String carName;
	private Engine engine;
	public Car(String carName, Engine engine) {
		//super();
		this.carName = carName;
		this.engine = engine;
	}
	public String getCarName() {
		return carName;
	}
	public Engine getEngine() {
		return engine;
	}
	@Override
	public String toString() {
		return "Car [carName=" + carName + ", engine=" + engine + "]";
	}
	
	
	
	
	

}
