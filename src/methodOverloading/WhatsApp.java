package methodOverloading;

public class WhatsApp {
	static void send(String a)
	{
		System.out.println("Sending text"+a);
	}
	static void send(int b)
	{
		System.out.println("Sending number"+b);
	}
	static void send(String c, int d)
	{
		System.out.println("Sending text with number"+c+d);
	}

	static void send( int e, String f)
	{
		System.out.println("Sending number with text"+e+f);
	}

}
