package Practice5;

import java.util.Scanner;

public class s6 {

	public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
		
		System.out.print("Enter a number:");
		int a=sc.nextInt();
		int b=0;
		for(int i=1;i<=10;i++) {
			System.out.printf("%dx%d= "+a*i+"\n",a,i);
			b+=a*i;
		}
		System.out.printf("Addition of products of %d is: "+b,a);
		
		sc.close();
	}

}
