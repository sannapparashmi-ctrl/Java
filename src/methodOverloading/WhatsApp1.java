package methodOverloading;

public class WhatsApp1 {
	 void send(String a)
	{
		System.out.println("Sending text"+a);
	}
	 void send(int b)
	{
		System.out.println("Sending number"+b);
	}
	 void send(String c, int d)
	{
		System.out.println("Sending text with number"+c+d);
	}

	 void send( int e, String f)
	{
		System.out.println("Sending number with text"+e+f);
	}

}
