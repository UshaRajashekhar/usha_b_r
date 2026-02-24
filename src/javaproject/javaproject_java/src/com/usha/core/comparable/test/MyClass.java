package com.usha.core.comparable.test;

import java.util.Comparator;

public class MyClass implements Comparator<Show> {

	@Override
	public int compare(Show sobj1, Show sobj2) {

		return sobj1.getCid()-sobj2.getCid();
	}



}
