package methodOverloading;

public class User {

	public static void main(String[] args) {
		WhatsApp.send("Hi");
		WhatsApp.send(100);
		WhatsApp.send("send"+100);
		WhatsApp.send(100+"send");

	}

}
