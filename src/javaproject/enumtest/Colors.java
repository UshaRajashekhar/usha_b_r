package javaproject.enumtest;

enum Color {
	RED, GREEN, BLUE, ORANGE;
}

enum Cars {
	MarutiSuzukiSwift, TataPunch, MahindraThar, AudiA4;
}

public class Colors {

	public static void main(String[] args) {

		Color c = Color.GREEN;
		
		switch (c) {
		case RED:
			System.out.println("red color");
			break;
		case GREEN:
			System.out.println("green color");
			break;
		case BLUE:
			System.out.println("blue color");
			break;

		}
		Cars ca = Cars.MarutiSuzukiSwift;
		System.out.println(ca);
		switch (ca) {
		case MarutiSuzukiSwift:
			System.out.println("MarutiSuzukiSwift car");
			break;
		case TataPunch:
			System.out.println("TataPunch car");
			break;
		case MahindraThar:
			System.out.println("MahindraThar car");
			break;
		case AudiA4:
			System.out.println("AudiA4 car");
			break;

		default:
			System.out.println("this name is not inculded in the group !! enter the car name");
		}

	}

}
