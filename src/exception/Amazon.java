package exception;
public class Amazon
{
	static void order(int amt)throws AmazonException
	{
		if(amt>500)
			System.out.println("Free Delivery");
		else
			throw new AmazonException("Charges applied");
	}
	
	public static void main(String[] args) 
	{
		try
		{
			order(300);
		}
		catch(AmazonException e)
		{
			System.out.println(e.getmsg());
		}

	}
}
 class AmazonException extends Exception
 {
	 private String msg;
	 AmazonException(String msg)
	 {
		 this.msg=msg;
		 
	 }
	 public String getmsg()
	 {
		 return msg;
		 
	 }
 }