package Advance_Java;

import java.util.LinkedList;

public class Linkedlist {

	public static void main(String[] args) {
//we can use most of arraylist method in linkedlist.All of method in hitesh arraylist prg can be used.		
		LinkedList<String> m1= new LinkedList<>();// new ArrayList<>(1); We cannot give size of Lili like arraylist
		m1.add("sd");
		m1.add("yuid");
		m1.add("dfd");
		m1.add("sedf");
		
		m1.addLast("bgyuk"); 
		System.out.println(m1.getFirst());
	}

}
