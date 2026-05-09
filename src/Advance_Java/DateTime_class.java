package Advance_Java;

import java.util.Date;
import java.util.TimeZone;

public class DateTime_class {

	public static void main(String[] args) {
//Java holds the number of milliseconds since 1 Jan 1970. millisec is stored in float value
		System.out.println(Long.MAX_VALUE);
		System.out.println("Milliseconds since 1970: "+System.currentTimeMillis());
		System.out.println("Years happen since 1970: "+System.currentTimeMillis()/1000/60/60/24/365);
//Date class most methods are depricated 
		Date d=new Date();
		System.out.println(d);
		System.out.println(d.getTime()/1000/3600/24/365);  //Depricated
		System.out.println(d.getDate());    //Depricated
//Java assumes 1900 is start year , means it calculates years since 1900
		System.out.println("year: "+d.getYear()+1900);
	
//TimeZone
		System.out.println(TimeZone.getAvailableIDs()[0]);
		System.out.println(TimeZone.getAvailableIDs()[303]);
	}

}
