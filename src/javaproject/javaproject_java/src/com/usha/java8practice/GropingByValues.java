package com.usha.java8practice;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


class Fruites{
	String name;
	int cost;
	Fruites(String name,int cost){
		this.name=name;
		this.cost=cost;
		
	}
	public String getName() {
		return name;
	}
	public int getCost() {
		return cost;
	}
	@Override
	public String toString() {
		return "Fruites [name=" + name + ", cost=" + cost + "]";
	}
	
}
public class GropingByValues {
	public static void main(String[] args) {
		List<Fruites>  list=new ArrayList<>();
		list.add(new Fruites("orange",100)) ;
		list.add(new Fruites("banana",150)) ;
		list.add(new Fruites("greaps",500)) ;
		list.add(new Fruites("pineapple",500)) ;
		
		Map<String,List<Fruites>> values=list.stream().collect(Collectors.groupingBy(Fruites::getName));
		System.out.println(values);
		
		String result=values.entrySet().stream().map(entry->entry.getKey()+":"+entry.getValue()).collect( Collectors.joining(","));
		System.out.println(result);

		values.forEach((name, cost)->{ 
			     System.out.println("name of the fruite::"+name+" cost :: "+cost);
			  });
		//Collection<List<Fruites>> collection =values.values();
		List<Integer> cost=values.values().stream().map(friuit-> friuit.get(0).getCost()).collect(Collectors.toList());
		System.out.println(cost);
		List<String>name=values.values().stream().map(n->n.get(0).getName()).collect(Collectors.toList());
		System.out.println(name);

		values.forEach((fruit, fruites) -> {
		    //System.out.println("fruite Name ::: " + fruit);
		    fruites.forEach(e ->
		        System.out.println(
		        		"Name of the fruit ::: " + e.getName()
		           + ",  Cost::: " + e.getCost() 
		        )
		    );
		});

		
		
		
	}

}
