package setinterface;

import java.util.ArrayList;
import java.util.List;


class Fruites{
	String fname;
	int cost;
	public String getFname() {
		return fname;
	}
	public void setFname(String fname) {
		this.fname = fname;
	}
	public int getCost() {
		return cost;
	}
	public void setCost(int cost) {
		this.cost = cost;
	}
}
public class CustomClass {
	public static void main(String[] args) {
		Fruites f=new Fruites();
		f.setFname("Apple");
		f.setCost(100);
		Fruites f1=new Fruites();

		f1.setFname("banana");
		f1.setCost(50);
		List<Fruites> list=new ArrayList<>();
		list.add(f);
		list.add(f1);
		
		for(Fruites s:list) {
			System.out.println(s.getFname()+"::"+s.getCost());
		}
	

	}

}
