package com.usha.core.comparable.test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
class Fruites{
	String fname;
	int cost;
	public Fruites(String fname,int cost) {
		this.fname=fname;
		this.cost=cost;
	}
	public String setFname(String fname) {
		return fname;
	}
	public int setCost(int cost) {
		return cost;
	}
	public String getFname() {
		return fname;
	}
	public int getCost() {
		return cost;
	}
}

class FruitesClass implements Comparator<Fruites>{

	@Override
	public int compare(Fruites o1, Fruites o2) {
	
		return o1.getCost()-o2.getCost();
	}
	
}
class FruitesName implements Comparator<Fruites>{

	@Override
	public int compare(Fruites o1, Fruites o2) {
		return o1.getFname().compareTo(o2.getFname());
	}
	
}

public class ComparatorClassEx {
	public static void main(String[] args) {
		List<Fruites> list=new ArrayList<>();
		list.add(new Fruites("orange",500));
		list.add(new Fruites("banana",100));
		list.add(new Fruites("apple",250));
		list.add(new Fruites("straberry",550));
		System.out.println("sorting class based on cost");

		Collections.sort(list,new FruitesClass());
		for(Fruites ff:list) {
			System.out.println(ff.getCost()+"-"+ff.getFname());
			
		}
		System.out.println("sorting class based on name");
		Collections.sort(list, new FruitesName());
		for(Fruites fs:list) {
			System.out.println(fs.getCost()+"-"+fs.getFname());
		}

	}
	
	

}
