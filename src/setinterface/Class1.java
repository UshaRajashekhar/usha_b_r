package setinterface;

import java.util.HashSet;

public class Class1 {

	public static void main(String[] args) {

		HashSet<Object>  hs=new  HashSet<>();
		hs.add(10);
		hs.add(20);
		hs.add(10);
		hs.add(null);
		hs.add("usha");
		System.out.println(hs);
		for(Object o:hs) {
			System.out.println(o);

		}
		System.out.println(hs.contains(10));
		System.out.println(hs.remove(null));
		System.out.println(hs);

		System.out.println(hs.isEmpty());
	}

}
