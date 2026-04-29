package polymorphism;

class Application
{
	void homepage()
	{
		System.out.println("Some feature");
	
	}
}
class Youtube extends Application
{
	void homepage()
	{
		System.out.println("Videos, Shorts, Search, Subscribe");
	
	}
}

class Gmail extends Application
{
	void homepage()
	{
		System.out.println("Indox, Emails, Items, Drafts");
	
	}
}

class Maps extends Application
{
	void homepage()
	{
		System.out.println("Seach, direction, saved, maps, recent");
	
	}
}

class Chrome
{
	static void menu(Application a) {
		a.homepage();
	}
	
	
}


public class MainClass {
public static void main(String[] args) {
	Youtube y= new Youtube();
	Chrome.menu(y);
	Gmail g=new Gmail();
	Chrome.menu(g);
	Maps m=new Maps();
	Chrome.menu(m);
	
}

}
