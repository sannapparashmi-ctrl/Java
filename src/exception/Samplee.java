package exception;

public class Samplee {

	public static void main(String[] args) 
	{
      System.out.println("Main Starts");
      String s="Hello";
      try
      {
    	  System.out.println(s.charAt(7));
      }
      catch (StringIndexOutOfBoundsException a)
      {
    	  System.out.println("String Index Out Of Bounds Exception  got handled");
      }
      
      
      System.out.println("Main Ends");
	}

}
