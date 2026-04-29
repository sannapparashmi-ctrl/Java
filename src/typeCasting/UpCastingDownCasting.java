package typeCasting;

class Sample1
{
	void add()
	{
		System.out.println("Hi");
	}
}

class Demo1 extends Sample1
{
	void sub()
	{
		System.out.println("Bye");
	}
}

public class UpCastingDownCasting {

	public static void main(String[] args) {
		
		Sample1 s = new Demo1();
		s.add();
		
		Demo1 d=(Demo1) s;
		d.add();
		d.sub();
		
		
		
	}

}
