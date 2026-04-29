package logicalPrograms;

public class FibonacciW {

	public static void main(String[] args) {
		int n=100;
		int f1=0;
		int f2=1;
		System.out.print(f1+" "+f2);
		for (;(f1+f2)<=n;)
		{
			int f3 =f1+f2;
			System.out.print(" "+f3);
			f1=f2;
			f2=f3;
		}

	}

}
