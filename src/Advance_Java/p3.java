package Advance_Java;

import java.util.Calendar;

public class p3 {
//Repeat 2 using calendar class
	public static void main(String[] args) {
			Calendar x=Calendar.getInstance();
			System.out.println(x.get(Calendar.HOUR_OF_DAY)+":"+x.get(Calendar.MINUTE)+":"+x.get(Calendar.SECOND));
	}

}
