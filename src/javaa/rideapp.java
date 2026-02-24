package javaa;
import java.util.Scanner;
interface rideservice
{
	void bookride(String pickup ,String destination);
	double calculatefare(double distance);
	
}
class bikeride implements rideservice
{
	public void bookride(String pickup ,String destination)
	{
		System.out.println("bike ride book from"+pickup+"to"+destination);
	}
	public double calculatefare(double distance)
	{
		double fare=distance*10;
		System.out.println("bike fare"+fare);
		return fare;
	}
}
class carride implements rideservice
{
	public void bookride(String pickup,String destination)
	{
		System.out.println("car ride booked from"+pickup+"to "+destination);
		
	}
	public double calculatefare(double distance)
	{
		double fare=distance*10;
		System.out.println("car fare"+fare);
		return fare;
	}
}
public class rideapp {
	public static void main(String[]args)
	{
		Scanner sc=new Scanner(System.in);
		rideservice ride;
		System.out.println("enter ride type");
		String type=sc.nextLine().toLowerCase();
		System.out.println("enter pickup location");
		String pickup=sc.nextLine();
		System.out.println("destinatin");
		String destination=sc.nextLine();
		System.out.println("enter distance");
		double distance=sc.nextDouble();
		if (type.equals("bike"))
		{
			ride=new bikeride();
			
		}
		else if(type.equals("car"))
		{
			ride=new carride();
		}
		else
		{
			System.out.println("invalid ride type");
			sc.close();
			return;
			
		}
		ride.bookride(pickup,destination);
		ride.calculatefare(distance);
		sc.close();
	}

}
