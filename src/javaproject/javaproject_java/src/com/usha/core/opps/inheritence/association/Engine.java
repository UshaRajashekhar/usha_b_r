package com.usha.core.opps.inheritence.association;

public class Engine {
	
	private String engineName;

	public Engine(String engineName) {
		this.engineName = engineName;
	}

	public String getEngineName() {
		return engineName;
	}

	@Override
	public String toString() {
		return "Engine [engineName=" + engineName + "]";
	}
	
	
	
	

}
