package Practice14;

import java.util.Scanner;

public class s2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		System.out.println("Enter a: ");
		int a=sc.nextInt();
		System.out.println("Enter b (0):");
		int b=sc.nextInt();
		try {
			int c=a/b;
		}
		catch(ArithmeticException e) {
			System.out.println("HaHa");
		}
		catch(IllegalArgumentException e) {
			System.out.println("HeHe");
		}
		sc.close();
	}

}
