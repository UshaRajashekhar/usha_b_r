package javaa;
class player
{
	String name;
	int age;
	int jersey;
	int matches;
	player(String name,int age,int jersey,int matches)
	{
		this.name=name;
		this.age=age;
		this.jersey=jersey;
		this.matches=matches;
	}
	void display()
	{
		System.out.println("name"+name+"age"+age+"jersey"+jersey+"matches"+matches);
	}
}
class cricket extends player
{
	int nomatch;
	cricket(String name,int age,int jersey,int matches,int nomatch)
	{
		super(name,age,jersey,matches);
		this.nomatch=nomatch;
	}
	void display()
	{
		super.display();
		System.out.println("no of matches"+nomatch);
	}
}
class football extends player
{
	int goals;
	football(String name,int age,int jersey,int matches,int goals)
	{
		super(name,age,jersey,matches);
		this.goals=goals;
	}
	void display()
	{
		super.display();
		System.out.println("goals"+goals);
	}
}
public class sports {
	public static void main(String[]args)
	{
		cricket c=new cricket("priya",19,5,78,2);
		football f=new football("usha",89,67,7,4);
		c.display();
		f.display();
		
	}

}
