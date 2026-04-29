package polymorphism;

class Whatsapp
{
	void send(int a)
	{
		System.out.println("Sending number "+ a);
	}
	void send(String b)
	{
		System.out.println("Sending text message "+b);
	}
	void send(int c,String d )
	{
		System.out.println("Sending number and text message "+c+d );
	}
	void send(String e, int f)
	{
		System.out.println("Sending text message and number "+e+f );
	}
	
}


public class CompileTimePolymorphism {

	public static void main(String[] args) {
Whatsapp w=new Whatsapp();
w.send(10);
w.send("Hello");
w.send(10,"Hello");
w.send("Hello", 20);

	}

}
