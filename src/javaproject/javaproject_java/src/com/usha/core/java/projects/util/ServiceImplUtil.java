package com.usha.core.java.projects.util;

import java.util.ArrayList;
import java.util.List;

public class ServiceImplUtil {
	
	public static <T>  List<T> serviceImplementation(T... arrCol) {
		List<T> list= new ArrayList<T>();
		 for(T obj:arrCol) {
			 list.add(obj);
		 }
		return list;
		
	}

}
