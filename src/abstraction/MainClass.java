package abstraction;


abstract interface Application
{
	public abstract void homepage();
}
class Youtube implements Application
{
	public void homepage()
	{
		System.out.println("Videos, shorts, search");
	}
}


class Map implements Application
{
	public void homepage()
	{
		System.out.println("Search, saved, direction, distance");
	}
}

class Gmail implements Application
{
	public void homepage()
	{
		System.out.println("Compose, Inbox, draft,Spam");
	}
}

class Chrome
{
	static void menu(Application a)
	{
		
		a.homepage();
	}
}

public class MainClass {

	public static void main(String[] args) {

Youtube y=new Youtube();
Chrome.menu(y);
Map m=new Map();
Chrome.menu(m);
Gmail g=new Gmail();
Chrome.menu(g);


	}

}
