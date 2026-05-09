package Advance_Java;

import java.util.ArrayList;
import java.util.Collections;
//import java.util.*;

//😊 We can make java docs of class & package also

public class arraylist {

	public static void main(String[] args) {
//see ORACLE Documentation for more knowledge of Collection Frameworks		
		ArrayList<String> m1= new ArrayList<>(4);
		ArrayList<String> q1= new ArrayList<>(1);
		m1.add("sad");
		m1.add("ss");
		m1.add(0,"koe");
		m1.set(0,"sv"); //set method will replace "koe"
		m1.add(2,"svd");
		m1.add(2,"op"); //this will replace svd element to position 3
		
		q1.addAll( m1);
		q1.add("sad");
		q1.add("scs");
		
		//m1.clear();  // it will delete the array elements
		
		System.out.println(q1);
		System.out.println();
		System.out.println(m1);
		System.out.println();
		
		System.out.println(m1.contains("ss"));
		System.out.println(m1.indexOf("op"));
		System.out.println(q1.lastIndexOf("sad"));
		System.out.println();
		
		//System.out.println(m1.size());  //this will print arraylist elements in list form
		for(int i=0;i<m1.size();i++) {
			System.out.println(m1.get(i));
		}
		//Collections.sort(q1);  //this will arrange ele in ascending order
		System.out.println();
		System.out.println(q1.retainAll(m1)); //Removes all ele from q1 which are not present in m1.Hence only common ele are retained 
		System.out.println(q1);
		//System.out.println(m1.removeAll(q1)); //Removes all ele from m1 which are not present in q1.
	
	}

}
