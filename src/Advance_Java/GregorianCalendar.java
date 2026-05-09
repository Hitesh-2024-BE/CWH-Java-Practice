package Advance_Java;
import java.util.Calendar;
import java.util.GregorianCalendar;
public class GregorianCalendar {
	//its working
	public static void main(String[] args) {
		Calendar x=Calendar.getInstance();
		GregorianCalendar a=new GregorianCalendar();
		System.out.println(a.isLeapYear(1798));  \\gives true or false
	}
}
