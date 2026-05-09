package Advance_Java;
//import java.time.format;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class p4 {
//Repeat 2 using java.time API
	public static void main(String[] args) {
		LocalTime b=LocalTime.now();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("k:m:s");
		String text = b.format(formatter);
		System.out.println(text);
		
	}

}
