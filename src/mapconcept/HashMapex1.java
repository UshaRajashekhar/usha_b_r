package mapconcept;

import java.util.HashMap;

public class HashMapex1 {

	public static void main(String[] args) {

		HashMap<Integer,Integer> map=new HashMap<>();
		map.put(1, 11);
		map.put(2, 22);
		map.put(3, 44);
		map.put(4, 33);
		map.put(1, 111);
		map.put(1, 111);
		map.put(3, 5555);
		map.put(4, 123);
		map.put(null, null);
		map.put(null, 123);//over ride the new values
		map.put(4, null);
		System.out.println(map);
	
		if(map.isEmpty()) {
			System.out.println("Map is Empty");
		}else {
			System.out.println("Map is not Empty");

		}
		System.out.println(map.get(null).hashCode());
		System.out.println(map.get(2));
		map.replace(3, 33);
		System.out.println(map);



		

		
	}

}
