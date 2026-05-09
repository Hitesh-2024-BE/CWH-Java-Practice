package Practice1;

import java.util.Scanner;

public class s2 {

	public static void main(String[] args) {
		Scanner sd = new Scanner(System.in);
		
		System.out.print("Enter your name:");
		String a=sd.nextLine();
		
		String c=" Hii name . Good morning";
		
		String b=c.replace("name",a);
		
		System.out.println(b);
		
		sd.close();
         
	}

}
