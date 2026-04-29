package encapsulation;

class Instagram
{
	private String psw="Dinga@123";
	public String get()
	{
		return psw;
	}
	public void set(String psw)
	{
		this.psw=psw;
	}
}


public class User {

	public static void main(String[] args) {
	Instagram i=new Instagram();
	System.out.println(i.get());
	i.set("Penga@345");
	System.out.println(i.get());

	}

}
