package Advance_Java;

import java.util.Date;

public class p2 {
//Use the date class in java to print time in following format:- 21:47:02
	public static void main(String[] args) {
		Date d=new Date();
		System.out.println(d.getHours()+":"+d.getMinutes()+":"+d.getMinutes());
	}

}
