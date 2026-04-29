package exception;

public class Smple {

	public static void main(String[] args) 
	{
      System.out.println("Main Starts");
      try
      {
    	  System.out.println(1/0);
      }
      catch (ArithmeticException e)
      {
    	  System.out.println("Arithmetic Exception got handled");
      }
      
      
      System.out.println("Main Ends");
	}

}
