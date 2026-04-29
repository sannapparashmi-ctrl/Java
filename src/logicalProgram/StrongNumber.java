package logicalProgram;

public class StrongNumber {

	public static void main(String[] args) {
		int n=145;
		int copy=n;
		int sum=0;
		while (n>0)
		{
			int rem=n%10;
			int fact=1;
			for(int i=1; i<=rem; i++)
			{
				fact=fact*i;
			}
			sum=sum+fact;
			n=n/10;
		}
			if (copy==sum)
				System.out.println("Its a strong NUmber");
			else
				System.out.println("Its not a Strong Number");
		}

	}


