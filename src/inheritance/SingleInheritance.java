package inheritance;
	class Sample
	{
		int a =10;
	}
	class Demo extends Sample
	{
		void add()
		{
			System.out.println("Hi");
		}
	}
	
	public class SingleInheritance {
	public static void main(String[] args) {
	
Demo d = new Demo();
System.out.println(d.a);
d.add();

	}

}
