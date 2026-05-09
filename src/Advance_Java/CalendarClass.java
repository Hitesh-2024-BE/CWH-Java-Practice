package Advance_Java;

import java.util.Calendar;
import java.util.TimeZone;

public class CalendarClass {

	public static void main(String[] args) {
	Calendar x=Calendar.getInstance();
	System.out.println(x.getCalendarType());
	System.out.println(x.getTimeZone());
	System.out.println(x.get(Calendar.DATE));
	System.out.println(x.get(Calendar.HOUR)+":"+x.get(Calendar.MINUTE)+":"+x.get(Calendar.SECOND)+" "+x.get(Calendar.AM_PM));
	System.out.println("Railway time: "+x.get(Calendar.HOUR_OF_DAY));
	System.out.println();
	
	Calendar y=Calendar.getInstance(TimeZone.getTimeZone("Asia/Singapore")); // Singapore timezone id
	System.out.println(y.getTimeZone().getID());
	
	}

}
