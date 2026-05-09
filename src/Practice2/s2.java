package Practice2;

import java.util.Scanner;

public class s2 {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.print("Enter number a:");
        float a = sc.nextFloat();
        
        int b=7;
        
        boolean c=a>b;
        System.out.println("a is greater than b: "+c);
        
        System.out.println("a is greater than b: "+(a>8));
        
sc.close();
	}

}
