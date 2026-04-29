package superkeyword;

class Amazon
{
	void buy()
	{
		System.out.println("One day delivery");
	}
}

class Fresh extends Amazon
{
	void send()
	{
		super.buy();
		System.out.println("One hour delivery");
	}
}
public class User1 {

	public static void main(String[] args) {
		Fresh f= new Fresh();
		f.send();

	}

}
