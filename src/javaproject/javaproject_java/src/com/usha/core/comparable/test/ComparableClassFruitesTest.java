package com.usha.core.comparable.test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparableClassFruitesTest {

	public static void main(String[] args) {
		List<ComparableClassFruites> list=new ArrayList<>();
		list.add(new ComparableClassFruites("banana",50));
		list.add(new ComparableClassFruites("apple",150));
		list.add(new ComparableClassFruites("mango",60));
		list.add(new ComparableClassFruites("pineapple",200));
		list.add(new ComparableClassFruites("pomogranet",100));
		
		Collections.sort(list);
		for(ComparableClassFruites o:list) {
			System.out.println("Fruite name ::  "+o.getFname()+"\t"+"fruite cost :: "+o.getCost());
		}
		
	}

}
