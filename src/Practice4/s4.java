package Practice4;

import java.util.Scanner;

public class s4 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int a=sc.nextInt();
		switch (a) {
		case 1 -> System.out.println("Monday");  
		case 2 -> System.out.println("Tuesday");
		case 3 -> System.out.println("Wednesday");
		case 4 -> System.out.println("Thursday");
		case 5 -> System.out.println("Friday");
		case 6 -> System.out.println("Saturday");
		case 7 -> System.out.println("Sunday");
		default->System.out.println("Enter valid number ");
		}
		
		/*
		switch(a) {
		case 1:
			System.out.println("Monday");
			break;    // break is compulsory while using " : "
		case 2:
			System.out.println("Tuesday");
			break;
		case 3:
			System.out.println("Wednesday");
			break;
	    case 4:
		    System.out.println("Thursday");
		    break;
		}
		*/
		
		
		/*if(a==1) {
			System.out.println("Monday");
		}
		if(a==2) {
			System.out.println("Tueday");
		}
		if(a==3) {
			System.out.println("Wednesday");
		}
		if(a==4) {
			System.out.println("Thursday");
		}
		if(a==5) {
			System.out.println("Friday");
		}
		if(a==6) {
			System.out.println("Saturday");
		}
		if(a==7) {
			System.out.println("Sunday");
		}
		else {
			System.out.println("Enter valid number");
		}*/
		sc.close();
	}

}
