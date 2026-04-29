package exception;

public class Demo {

	public static void main(String[] args) 
	{
      System.out.println("Main Starts");
      Demo d=null;
      try
      {
    	  System.out.println(d.hashCode());
      }
      catch (NullPointerException p)
      {
    	  System.out.println("Null Pointer Exception got handled");
      }
      
      
      System.out.println("Main Ends");
	}

}
