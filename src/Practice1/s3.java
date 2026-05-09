package Practice1;

import java.util.Scanner;

public class s3 {

	public static void main(String[] args) {
		Scanner vs=new Scanner(System.in);
		
		System.out.print("Enter :");
        boolean a=vs.hasNextInt();
        System.out.println(a);
        vs.nextLine();    // Clear buffer
        
        System.out.print("Enter :");
        boolean b=vs.hasNextFloat();
        System.out.println(b);
        vs.nextLine();    // Clear buffer
        
        System.out.print("Enter :");
        boolean c=vs.hasNextLine();
        System.out.println(c);
        
        vs.close();
		
	}

}
