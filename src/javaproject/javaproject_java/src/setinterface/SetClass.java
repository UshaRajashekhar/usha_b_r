package setinterface;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Stack;
import java.util.Vector;
public class SetClass {
	public static void main(String[] args) {

		Set<String> set=new HashSet<>();
		set.add("Java");
		set.add("dbms");
		set.add("plsql");
		set.add(null);
		set.add("python");
		set.add("dbms");
		System.out.println("======using iterator==========");
		Iterator itr=set.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println("======using for-each-loop==========");
		for(String s:set) {
			System.out.println(s);
		}
		System.out.println("======using list iterator==========");

		List<Integer> list=new ArrayList<>();
		list.add(10);//list allows  duplicate
		list.add(20);
		list.add(10);
		list.add(30);
		Iterator  i=list.iterator();
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		System.out.println("======using for-loop==========");
		for(int j=0;j<list.size();j++) {
			System.out.println(list.get(j));
		}
		System.out.println("======using vector and enumeration==========");

		Vector<Integer> v=new Vector<>();
		v.add(10);
		v.add(10);
		v.add(20);
		v.add(30);
		v.add(50);
		Enumeration<Integer> e=v.elements();
		while(e.hasMoreElements()) {
			System.out.println(e.nextElement());
		}
		System.out.println("======using Stack and enumeration==========");

		Stack<String> s=new Stack<>();
		s.add("A");
		s.add("D");
		s.add("B");
		s.add("C");
		s.add("A");
		Enumeration<String> en=s.elements();
		while(en.hasMoreElements()) {
			System.out.println(en.nextElement());
		}

		
	}
}
