package Advance_Java;

import java.util.ArrayDeque;

public class deque {

	public static void main(String[] args) {
		ArrayDeque<Integer> m1= new ArrayDeque <>(3);
		m1.add(3);
		m1.add(51);
		m1.offerFirst(6);
		System.out.println(m1.offerLast(39));
		m1.add(45);
		//m1.addLast(78);  //not working bro
		m1.add(9); 
		System.out.println(m1.peekFirst());
		System.out.println(m1.getFirst());
		//System.out.println(m1.offerLast(39));      //not working bro
		System.out.println(m1.pop());
		System.out.println(m1);
	}

}
