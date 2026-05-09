package Practice5;

import java.util.Scanner;

public class s3 {

	public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
		
		System.out.print("Enter a number:");
		int a=sc.nextInt();
		for(int i=1;i<=10;i++)   // in for loop if writing one line code in for block , then '{}' is not compulsory
			System.out.printf("%dx%d= "+a*i+"\n",a,i);
		
		sc.close();
	}

}
