package inheritance;

class Lion
{
	int a =10;
}
class Tiger extends Lion
{
	void add()
	{
		System.out.println("Hiii");
	}
} 
class Elephant extends Tiger
{
	void sub()
	{
		System.out.println("Byeee");
	}
} 

class Snake extends Lion
{
	void disp()
	{
		System.out.println("Hello");
	}
} 
public class Hybrid {

	public static void main(String[] args) {
	Elephant e=new Elephant();
	System.out.println(e.a);
	e.add();
	e.sub();
	Snake s=new Snake();
	System.out.println(s.a);
	s.disp();
	

	}

}
