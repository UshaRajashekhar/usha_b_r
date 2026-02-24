package string;

public class Class4 {

	public static void main(String[] args) {

		StringBuffer sb=new StringBuffer();
		sb.append("usha");
		sb.append("priya");
		System.out.println(sb);
		StringBuffer sb1=new StringBuffer("my name is usha");
		System.out.println(sb1);
		sb1.insert(0, "hello ");
		System.out.println(sb1);
		//System.out.println(sb1.delete(0, 2));
		System.out.println(sb1.replace(0, 5, "hi"));


		System.out.println(sb1.reverse());
		//reversing string
		String name="nevr stop until you are proud";
		StringBuffer buffer=new StringBuffer(name);
		System.out.println(buffer.reverse());
		System.out.println(sb.compareTo(sb1));
		



		
	}

}
