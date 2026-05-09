package Advance_Java;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class timeAPI {

	public static void main(String[] args) {
// These classes are immutable
		
		LocalDate a=LocalDate.now();
		System.out.println(a.getDayOfYear());
		System.out.println(a);
		
		LocalTime b=LocalTime.now();
		System.out.println(b.getHour());
//shows time in milliseconds
		System.out.println(b);
		
		LocalDateTime c = LocalDateTime.now();
		System.out.println(c);
	}

}
