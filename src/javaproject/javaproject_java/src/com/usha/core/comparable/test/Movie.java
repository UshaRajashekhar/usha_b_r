package com.usha.core.comparable.test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Movie {
	String mname;
	int re_date;

	public Movie(String mname,int  re_date) {
		this.mname=mname;
		this.re_date=re_date;
		
	}

	public String getMname() {
		return mname;
	}

	public int getRe_date() {
		return re_date;
	}
	public static void main(String[] args) {

		Movie mov1=new Movie("milana",2005);
		Movie m2=new Movie("raja",2002);
		Movie m3=new Movie("amaran",2024);
		Movie m4=new Movie("jayam",2002);
		List<Movie>list=new ArrayList<>();
		list.add(mov1);
		list.add(m2);
		list.add(m3);
		list.add(m4);
		Collections.sort(list, new MovieTest());
		//Collections.sort(list, new MnameComparater());
		for(Movie m:list) {
			System.out.println("movie-name :: "+m.getMname()+"\t"+"Relese-date :: "+m.getRe_date());
		}

	}


}
