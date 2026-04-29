package exception;

public class ShadiDotCom 
{
static void signup(int age)throws MarriageException
{
	if (age>=21)
		System.out.println("Happy Life");
	else
		throw new MarriageException("You are a child");
}
	public static void main(String[] args) 
	{
	try
	{
		signup(16);
	}
	catch(MarriageException e)
	{
		System.out.println(e.get());
	}

	}

}
class MarriageException extends Exception
{
	private String msg;
	MarriageException(String msg)
	{
		this.msg=msg;
	}
	public String get()
	{
		return msg;
	}
}