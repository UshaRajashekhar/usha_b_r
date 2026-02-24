package setinterface;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

class Bank {
	String username;
	long phnum;
	long acnum;

	public Bank(String username, long phnum, long acnum) {
		super();
		this.username = username;
		this.phnum = phnum;
		this.acnum = acnum;
	}

	public String getUsername() {
		return username;
	}

	public long getPhnum() {
		return phnum;
	}

	public long getAcnum() {
		return acnum;
	}

	@Override
	public String toString() {
		return "Bank [username=" + username + ", phnum=" + phnum + ", acnum=" + acnum + "]";
	}

}

public class BankDeatilsMap {
	public static void main(String[] args) {
		Map<String, Bank> m = new HashMap<>();
		m.put("Raju", new Bank("Raju", 789456123l, 20021563l));
		m.put("Puneeth", new Bank("Puneeth", 129456123l, 30221563l));
		m.put("Ramesh", new Bank("Ramesh", 36987452l, 10012012l));
		m.put("Soumya", new Bank("Soumya", 12365478l, 702587400l));
		System.out.println("User Name :: " + m.get("Raju").getUsername() + "\t AccountNumber :: "
				+ m.get("Raju").getAcnum() + "\tPhoneNumber :: " + m.get("Raju").getPhnum());
		System.out.println("\n");
		System.out.println(m);

		System.out.println("using set");
		Set<Map.Entry<String, Bank>> set = m.entrySet();
		for (Map.Entry<String, Bank> entry : set) {
			System.out.println(entry.getKey() + ":" + entry.getValue());
			
		}
		System.out.println("\n");
		for (Map.Entry<String, Bank> entry : set){
			System.out.println(entry.getKey() + " -> " + entry.getValue().getUsername() + " : "
					+ entry.getValue().getAcnum() + " : " + entry.getValue().getPhnum());
		}

	}

}
