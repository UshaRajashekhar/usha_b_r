package com.usha.core.comparable.test;

import java.util.Comparator;

public class MovieTest implements Comparator<Movie>{

	@Override
	public int compare(Movie o1, Movie o2) {
		return o1.getRe_date()-o2.getRe_date();
	}

	
}
