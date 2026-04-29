package encapsulation;

class Bank
{
	private int  atmPin=1234;
	public int getatmPin()
	{
		return atmPin;
	}
	public void setatmPin(int atmPin)
	{
		this.atmPin=atmPin;
	}
}


public class User2 
{

	public static void main(String[] args) {
	Bank b=new Bank();
	System.out.println(b.getatmPin());
	b.setatmPin(5432);
	System.out.println(b.getatmPin());

	}

}
