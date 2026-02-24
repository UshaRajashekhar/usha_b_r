package com.usha.core.comparable.test;

import java.util.Comparator;

public class ShowSNameComparator implements Comparator<Show>{

	@Override
	public int compare(Show s1, Show s2) {
		return  s1.getSname().compareTo(s2.getSname());	
	}

}
