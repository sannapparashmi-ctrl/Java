package inheritance;


class Sample1
{
	int a =10;
}
class Demo1 extends Sample1
{
	void add()
	{
		System.out.println("Hi");
	}
} 
class Test extends Demo1
{
	void sub()
	{
		System.out.println("Bye");
	}
} 


public class MultiLevel {

	public static void main(String[] args) {
	
Test t=new Test();
System.out.println(t.a);
t.add();
t.sub();
	}

}
