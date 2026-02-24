package hh;
import java.util.Scanner;
public class maraton {
public static void main(String[]args)
{
	Scanner sc=new Scanner(System.in);
	System.out.println("enter participents");
	int n=sc.nextInt();
	int[]scores=new int[n];
	System.out.println("enter performance");
	for(int i=0;i<n;i++)
	{
		scores[i]=sc.nextInt();
	}
	int best=Integer.MIN_VALUE,secondbest=Integer.MIN_VALUE;
	for(int score:scores)
	{
		if(score>best)
		{
			secondbest=best;
			best=score;
		}
		else if(score>secondbest && score<best)
		{
			secondbest=score;
		}
	}
	System.out.println("best performance "+best);
	System.out.println("second performance "+secondbest);
}
}
