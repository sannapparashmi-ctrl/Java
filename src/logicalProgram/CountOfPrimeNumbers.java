package logicalProgram;

public class CountOfPrimeNumbers {

	public static void main(String[] args) {
	int cop=0;
	for (int j=1; j<=200;j++)
	{
		int count=0;
		for(int i=1;i<=j;i++)
		{
			if(j%i==0)
				count++;
			
		}
		if(count==2)
			cop++;
		
	}
	System.out.println("Count of the prime number "+ cop);
	}

}
