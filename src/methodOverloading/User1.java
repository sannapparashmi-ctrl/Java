package methodOverloading;

public class User1 {

	public static void main(String[] args) {
		WhatsApp1 w=new WhatsApp1();
		w.send("Hi");
		w.send(100);
		w.send("hi",100);
		w.send(100,"hi");
	}

}
