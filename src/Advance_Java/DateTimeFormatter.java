package Advance_Java;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeFormatter {
//its working
	public static void main(String[] args) {
		LocalDateTime c = LocalDateTime.now();
		//System.out.println(c);
		DateTimeFormatter a=DateTimeFormatter.ofPattern("dd/mm/yyyy -- E h:m a");
		
		String myDate= c.format(a);
		System.out.println(myDate);
		
	}

}
