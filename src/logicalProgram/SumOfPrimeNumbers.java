package logicalProgram;

public class SumOfPrimeNumbers {

	public static void main(String[] args) {
	int sum=0;
	for(int j=1;j<=3;j++)
	{
		int count=0;
		for(int i=1; i<=j;i++)
		{
			if(j%i==0)
				count++;
			
		}
		if(count==2)
			sum=sum+j;
	}
System.out.println("Sum of prime numbers "+sum);
	}

}
