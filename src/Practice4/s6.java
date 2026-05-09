package Practice4;

import java.util.Scanner;

public class s6 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter website:");
		String a=sc.nextLine();
		if(a.endsWith(".com")) {
			System.out.println("Commercial website");
		}
		else if(a.endsWith(".in")) {
			System.out.println("Indian website");
		}
		else if(a.endsWith(".org")) {
			System.out.println("Organisation website");
		}
		sc.close();

	}

}
