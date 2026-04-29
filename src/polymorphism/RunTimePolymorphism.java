package polymorphism;

class Animal
{
	void sound()
	{
		System.out.println("Some sound");
	}
}

class Dog extends Animal
{
	void sound()
	{
		System.out.println("Bow Bow");
	}
}

class Cat extends Animal
{
	void sound()
	{
		System.out.println("Meow Meow");
	}
}
class Snake extends Animal
{
	void sound()
	{
		System.out.println("Buss Buss");
	}
}

class Simulator
{
	static void ansim(Animal a) {
		a.sound();
	}
}


public class RunTimePolymorphism {

	public static void main(String[] args) {
	
Dog d = new Dog();
Simulator.ansim(d);
Cat c=new Cat();
Simulator.ansim(c);
Snake s = new Snake();
Simulator.ansim(s);;

	}

}
