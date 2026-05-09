package Advance_Java;

import java.util.HashSet;

public class p5 {
//Create a set java. Try to store duplicate elements inside this set & verify that only one instance is stored
	public static void main(String[] args) {
		HashSet<Integer> o=new HashSet<>(5,0.75f);
		o.add(6);
		o.add(67);
		o.add(9);
		o.add(2);
		o.add(6);
		System.out.println(o); // Hence verified that only one instance is stored
	}

}
