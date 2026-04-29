package abstractClass;

abstract class Instav3
{
	abstract void signup();
	abstract void login();
	abstract void homepage();

}
abstract class Instav4 extends Instav3
{
	void signup()
	{
		System.out.println("Signup page login");
	}
	void login()
	{
		System.out.println("Login Page login");
	}

}
class Instav5 extends Instav4
{
	void homepage()
	{
		System.out.println("Homepage login");
	}
}

public class ImplementationClass {

	public static void main(String[] args) {
		
		Instav5 i= new Instav5();
		i.signup();
		i.login();
		i.homepage();
	}

}
