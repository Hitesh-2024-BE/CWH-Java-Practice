package Advance_Java;

import java.util.ArrayList;

public class p1 {
//Create Arraylist & store names of 5 students inside it. Print it using for-each loop
	public static void main(String[] args) {
		ArrayList<String> arr= new ArrayList<>(4);
		arr.add("thor");
		arr.add("thanos");
		arr.add("iron man");
		arr.add("panther");
		arr.add("groot");
		for(String a:arr) {
			System.out.println(a);
		}
	}

}
