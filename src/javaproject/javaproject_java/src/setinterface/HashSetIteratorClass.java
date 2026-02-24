package setinterface;

import java.util.HashSet;
import java.util.Iterator;
import java.util.ListIterator;

public class HashSetIteratorClass {
	public static void main(String[] args) {
		HashSet  hs = new HashSet();
		hs.add("java");
		hs.add(10);
		hs.add(20.50f);
		hs.add(10.200);
		hs.add("sql");
		hs.add("java");
		System.out.println(hs.size());
		System.out.println("using for-each loop");
		for(Object o:hs) {
			System.out.println(o);
		}
		System.out.println("using iterator interface");

		Iterator  itr = hs.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
			
			
		}
		
	}

}
