package com.usha.core.comparable.test;

import java.util.Comparator;

public class MnameComparater implements Comparator <Movie>{

	
	@Override
	public int compare(Movie o1, Movie o2) {
		return o1.getMname().compareTo(o2.getMname());
	}

}
