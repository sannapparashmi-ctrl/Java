package exception;

import java.util.LinkedList;

public class Linked_List {

	public static void main(String[] args) {
		LinkedList l=new LinkedList();
		l.add(19);
		l.add(56.4);
		l.add(true);
		l.add("Hi");
		l.add(null);
		l.add('A');
		l.add("Hi");
		l.add(null);
		l.add('A');
		l.add('A');
		l.add(null);
		
		System.out.println(l);
		System.out.println(l.get(1));
		System.out.println(l.peek());
		System.out.println(l);
		System.out.println(l.poll());
		System.out.println(l);

	}

}
