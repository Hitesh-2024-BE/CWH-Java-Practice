package Practice3;

import java.util.Scanner;

public class s1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
	
		 String a="  Hi🤖tesh";
	System.out.println(" A string:"+a);
	System.out.println("output:");
	 
	 System.out.println(a.toLowerCase());
	 System.out.println(a.length());
	 System.out.println(a.toUpperCase());
	 System.out.println(a.trim());
	 System.out.println(a.substring(3));
	 System.out.println(a.substring(2,5));//count 0,1,2.....
	 System.out.println(a.charAt(2));//ruturns char at a location x.count 0,1,2...
	 System.out.println(a.codePointAt(4));//returns unicode of  a character. Count 0,1,2....
	 System.out.println(a.codePointBefore(3));//returns unicode of  a character. count 1,2,3....
System.out.println(a.codePointCount(1, 5));/*here 1 is inclusive and 5 is exclusive.count start
 from 0,1.. Yes, codePointCount() gives surrogate pairs(😂😊🚒) a count of 1, treating them as a
  single Unicode code point, not as two char values.*/
System.out.println(a.compareTo("b"));//it will gives difference between 'H' & 'b' according to unicode
System.out.println(a.replace('H', 'R'));
System.out.println(a.startsWith("  H"));
System.out.println(a.startsWith("H",02));//USE " NOT '
System.out.println(a.endsWith("h"));
System.out.println(a.indexOf('h'));	 
System.out.println(a.equals("Hi🤖tesh"));
System.out.println(a.equalsIgnoreCase("  hi🤖tesh"));
System.out.println(a.repeat(10));

String x="23";
System.out.println(Integer.parseInt(x));

String b="hobhbihs";
System.out.println(b.lastIndexOf('h',3));

String c="i am happy man";
System.out.println(c.replace(" ", "_"));

sc.close();
	}
}
