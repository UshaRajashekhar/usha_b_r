package practice;

import java.util.ArrayList;
import java.util.List;

public class ListEx {

	public static void main(String[] args) {

		String str="java is a high level programming language java is simple java is robust high performence ";
		 str=str.toUpperCase();
		 String[] strArr=str.split(" ");
		
		
		List<String>list=new ArrayList<>();
		
		for(String strObj:strArr) {
			if(list.contains(strObj)) {
				list.add(strObj);
				//System.out.println(list);
			}else {
				list.add(strObj);

			}
		
		}
		System.out.println(list);
	}

}
