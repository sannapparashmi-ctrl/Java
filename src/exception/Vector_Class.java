package exception;
import java.util.Vector;
public class Vector_Class {

	public static void main(String[] args) 
	{
	Vector v=new Vector();
	v.add(19);
	v.add(56.4);
	v.add(true);
	v.add("Hi");
	v.add(null);
	v.add('A');
	v.add("Hi");
	v.add(null);
	v.add('A');
	v.add('A');
	v.add(null);
	
	System.out.println(v);
	System.out.println("Size "+ v.size());
	System.out.println("Capacity "+ v.capacity());

	}

}
