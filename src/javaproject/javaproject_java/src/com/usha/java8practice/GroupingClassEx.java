package com.usha.java8practice;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

class Movie{
	String name;
	int ticket;
	
	Movie(String name,int ticket){
		this.name=name;
		this.ticket=ticket;
		
		
	}

	public String getName() {
		return name;
	}

	public int getTicket() {
		return ticket;
	}

	@Override
	public String toString() {
		return "Movie [name=" + name + ", ticket=" + ticket + "]";
	}
	
}
public class GroupingClassEx {
	public static void main(String[] args) {
		List<Movie> movie=new ArrayList<>();
		movie.add(new Movie("abc",10));
		movie.add(new Movie("bcd",5));
		movie.add(new Movie("xyz",12));
		movie.add(new Movie("cdb",6));
		movie.add(new Movie("mno",8));
		Map<String,List<Movie>> result=movie.stream().collect(Collectors.groupingBy(Movie::getName));
		System.out.println(result);
		result.forEach((name,ticket)->{
			ticket.forEach(n->{
				System.out.println(n.getName()+","+n.getTicket());
			});
			
		});
		String str="java python sql java ";
		String s[]=str.split(" ");
		Map<Integer, Long> m=str.chars().mapToObj(c->c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(m);
		
		
		
		


		
	}

}
