package methodOverriding;

class Whatsapp_V1
{
	void send()
	{
		System.out.println("Text message");
	}
}

class Whatsapp_V2 extends Whatsapp_V1
{
	void send()
	{
		System.out.println("Text messgae, Photos, Emojis, Stickers");
	}
}
public class User {

	public static void main(String[] args) {
		
		Whatsapp_V2 w= new Whatsapp_V2();
		w.send();
		
	}

}
