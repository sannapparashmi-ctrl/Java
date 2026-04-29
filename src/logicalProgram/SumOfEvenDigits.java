package logicalProgram;

public class SumOfEvenDigits {

	public static void main(String[] args) {
	int a=1234;
	int sum1=0;
	while(a>0)
	{
	int rem1=a%10;
	if(rem1%2==0)
	{
		sum1=sum1+rem1;
	}
	a=a/10;
	}
	System.out.println(sum1);
	}

}
