package string;

public class StringPallindrome {

	public static void main(String[] args) 
	{
      String s="malayalam";
      String rev="";
      for (int i=s.length()-1; i>=0;i--)
      {
    	  char ch=s.charAt(i);
    	  rev=rev+ch;
      }
if (s.equals(rev))
	System.out.println("Its a String Pallindrome");
else
	System.out.println("Its not a STring Pallindrome");
	}

}
