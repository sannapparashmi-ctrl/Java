package exception;
import java.util.PriorityQueue;
public class Priority_Queue {

	public static void main(String[] args) 
	{
	PriorityQueue p=new PriorityQueue();
	p.add(20);
	p.add(30);
	p.add(40);
	p.add(60);
	p.add(100);
    System.out.println(p);
    System.out.println(p.peek());
    System.out.println(p);
    System.out.println(p.poll());
    System.out.println(p);
	}

}