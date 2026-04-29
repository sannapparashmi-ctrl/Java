package abstraction;

abstract interface Animal
{
	public abstract void sound();
}
class Dog implements Animal
{
	public void sound()
	{
		System.out.println("Bow Bow");
	}
}
class Cat implements Animal
{
	public void sound()
	{
		System.out.println("Meow Meow");
	}
}
class Snake implements Animal
{
	public void sound()
	{
		System.out.println("Buss Buss");
	}
}

class Simulator
{
	static void ansim(Animal a)
	{
		a.sound();
	
	}
}
public class MainClass1 {

	public static void main(String[] args) {
	Dog g=new Dog();
	Simulator.ansim(g);
	Cat c=new Cat();
	Simulator.ansim(c);
	Snake s=new Snake();
	Simulator.ansim(s);

	}

}
