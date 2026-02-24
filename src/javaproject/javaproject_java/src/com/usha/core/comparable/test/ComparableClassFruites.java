package com.usha.core.comparable.test;

public class ComparableClassFruites  implements Comparable<ComparableClassFruites>{
	String fname;
	int cost;
	
	
	public ComparableClassFruites(String fname,int cost ) {
		this.fname=fname;
		this.cost=cost;
		
	}

	public String getFname() {
		return fname;
	}

	public int getCost() {
		return cost;
	}

	@Override
	public String toString() {
		return "ComparableClassFruites [fname=" + fname + ", cost=" + cost + "]";
	}

	/*@Override
	public int compareTo(ComparableClassFruites fruites) {
		if(this.cost==fruites.getCost()) {
			return 0;

		}else if(this.cost>fruites.getCost()) {
			return 1;
		}else {
			return -1;
		}
	}
	*/
	public int compareTo(ComparableClassFruites f) {
		return this.fname.compareTo(f.getFname());
	}

}
