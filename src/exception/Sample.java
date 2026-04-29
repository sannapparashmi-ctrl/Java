package exception;

public class Sample {

	public static void main(String[] args) 
	{
      System.out.println("Main Starts");
      int [] arr= {1,2,3};
      
      try
      {
    	  System.out.println(arr[3]);
      }
      catch (ArrayIndexOutOfBoundsException a)
      {
    	  System.out.println("Array Index Out Of Bounds Exception  got handled");
      }
      
      
      System.out.println("Main Ends");
	}

}
