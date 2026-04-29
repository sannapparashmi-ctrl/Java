package inheritance;

class Sample2
{
	int a =10;
}
class Demo2 extends Sample2
{
	void add()
	{
		System.out.println("Hii");
	}
} 
class Test2 extends Sample2
{
	void sub()
	{
		System.out.println("Byee");
	}
} 

public class Hierarchical {

	public static void main(String[] args) {
		Demo2 d=new Demo2();
		System.out.println(d.a);
		d.add();
		Test2 t=new Test2();
		System.out.println(t.a);
        t.sub();

	}

}
