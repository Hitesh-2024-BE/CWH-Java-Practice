package Practice4;

import java.util.Scanner;

public class s3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter your income: ");
		double a=sc.nextFloat();
	
		if(a<=250000) {
		 System.out.println("no tax");}
		else if(a>250000 && a<=500000) {
			double b=(a-250000)*5/100f;
			 System.out.println("Tax you have to pay is:"+b);}
		else if(a>500000 && a<=1000000) {
			double b=(500000-250000)*5/100f;
			double c=b+(a-500000)*20/100f;
			System.out.println("Tax you have to pay is:"+c);}
	    else {
	    	double b=(500000-250000)*5/100f;
	    	double c=(1000000-500000)*20/100f;
	    	double d=b+c+(a-1000000)*30/100f; 
		    System.out.printf("Tax you have to pay on %f is:"+d,a); }
		sc.close();
 }
}


