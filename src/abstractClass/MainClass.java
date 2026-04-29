package abstractClass;

abstract class Instav1
{
	abstract void signup();
	abstract void login();
	abstract void homepage();

}
class Instav2 extends Instav1
{
	void signup()
	{
		System.out.println("Signup page");
	}
	void login()
	{
		System.out.println("Login Page");
	}
	void homepage()
	{
		System.out.println("Homepage");
	}
	
}

public class MainClass {

	public static void main(String[] args) {
		Instav2 i= new Instav2();
		i.signup();
		i.login();
		i.homepage();
		
		

	}

}
