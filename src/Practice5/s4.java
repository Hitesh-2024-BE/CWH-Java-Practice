package Practice5;

import java.util.Scanner;

public class s4 {

	public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
		
		System.out.print("Enter a number:");
		int a=sc.nextInt();
		for(int i=10;i>=0;i--) {
			System.out.printf("%dx%d= "+a*i+"\n",a,i);
		}
		
		sc.close();

	}

}
