package interfaceType;

abstract interface Instav1
{
	public abstract void signup();
	public abstract void login();
	public abstract void homepage();

}
class Instav2 implements Instav1
{
	public void signup()
	{
		System.out.println("Signup page");
	}
	public void login()
	{
		System.out.println("Login Page");
	}
	public void homepage()
	{
		System.out.println("Homepage");
	}
}

public class MainClass {

	public static void main(String[] args) {
		
		
		Instav2 i =new Instav2();
		i.signup();
		i.login();
		i.homepage();
		

	}

}
