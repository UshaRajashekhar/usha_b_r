package com.usha.core.opps.inheritence.association;

public class CompositionExTest {

	public static void main(String[] args) {
		
		Engine e= new Engine(" Golf R20");
		Car c= new Car("Volkswagen", e ); // without engine , we cann't running the car- tigtly coupled- strong relationship ship between car and engine objects is called Composition.
		
		System.out.println("Car Name :: "+c.getCarName() + " Engine Name ::"+ c.getEngine().getEngineName());

	}

}
