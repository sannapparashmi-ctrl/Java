package interfaceType;

abstract interface Insta1
{
	public abstract void signup();
	public abstract void login();
	public abstract void homepage();
}
abstract class Insta2 implements Insta1
{
	public void signup()
	{
		System.out.println("Signup Page/");
	}
	public void login()
	{
		System.out.println("Login Page/");
	}
}

class Insta3 extends Insta2
{
	public void homepage()
	{
		System.out.println("Home Page/");
	}
}	
public class Interface {

	public static void main(String[] args) {
		
		Insta3 i=new Insta3();
		i.signup();
		i.login();
		i.homepage();
	}

}
