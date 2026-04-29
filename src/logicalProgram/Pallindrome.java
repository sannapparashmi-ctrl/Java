package logicalProgram;

public class Pallindrome {

	public static void main(String[] args) {
	int n = 1211;
	int copy=n;
	int rev=0;
	while(n>0)
	{
		int rem= n%10;
		rev=(rev*10)+rem;
		n=n/10;
	}
if (copy==rev)
	System.out.println("Its a Pallindrome");
else 
	System.out.println("Its not a pallindrome");
	}

}
