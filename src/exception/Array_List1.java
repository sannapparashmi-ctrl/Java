package exception;
import java.util.ArrayList;

public class Array_List1 
{
	public static void main(String[] args) 
	{
	
		ArrayList a=new ArrayList();
		a.add(10);
		a.add(20);
		a.add('A');
		a.add(5.7);
		System.out.println(a);//[10, 20, A, 5.7]
		a.remove((Object)20);
		System.out.println(a);//[10, A, 5.7]
		a.remove((Object)'A');
		System.out.println(a);//[10, 5.7]
		a.remove(5.7);
		System.out.println(a);//[10]
		
		
	}

}
