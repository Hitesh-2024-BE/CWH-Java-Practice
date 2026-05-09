package Practice4;

import java.util.Scanner;

public class s2 {

	public static void main(String[] args) {
		
Scanner sc= new Scanner(System.in);
		
		System.out.print("Maths marks:");
		float a= sc.nextFloat();
		double x=a/70*100f;
		if(a>70) {
			System.out.println("Enter valid marks for maths ");
		}
		
		System.out.print("Physics marks:");
		float b= sc.nextFloat();
		double y=b/70*100f;
		if(b >70) {
			System.out.println("Enter valid marks for Physics ");
		}
		
		System.out.print("Chemistry marks:");
		float c= sc.nextFloat();
		double z=c/70*100f;
		if(c>70) {
			System.out.println("Enter valid marks for Chemistry ");
		}
		
		double d=(a+b+c)/210*100;		
		
		if(x<33) {
			System.out.printf("Failed in Maths due to %f percent \n",x);
		}
		
		if(y<33) {
			System.out.printf("Failed in Physics due to %f percent \n",y);
		}
		if(z<33) {
			System.out.printf("Failed in Chemistry due to %f percent \n ",z);
		}
		
		
		if(z<33 && x<33 && y<33 && d<40) {
				System.out.printf("Failed in Exam: %f \n",d);
		}
		else if(z<=100 && x<=100 && y<=100 && d<=100 ) {
			 System.out.printf("Passed in Exam: %f \n",d);
		 }
		else {
		     System.out.println("Enter valid marks for subject!!");
		}
		
		sc.close();		
		
	}

}
