package javaa;

import java.util.Scanner;

interface RideService {
	void bookservice();
}
class BikeRide implements RideService {
	String name = "bikeride";

	@Override
	public void bookservice() {

	}
}
class Carride implements RideService {
	String name = "carride";

	@Override
	public void bookservice() {

	}
}
public class Uber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Carride c = new Carride();
		c.bookservice();
		c.name = "";
		BikeRide b = new BikeRide();
		b.bookservice();
		b.name = "";
		System.out.println("Eneter service :: ");

		String s = sc.next();
		System.out.println("enterd service  " + s);

	}

}
