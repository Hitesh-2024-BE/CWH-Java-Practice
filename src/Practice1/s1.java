package Practice1;

import java.util.Scanner;

public class s1 {

	public static void main(String[] args) {
		Scanner as=new Scanner(System.in);
		
		System.out.print("Enter maths marks:");
        float a = as.nextFloat();
        
        System.out.print("Enter physics marks:");
        float b = as.nextFloat();
        
        System.out.print("Enter chemistry marks:");
        float c = as.nextFloat();
        
        float d=(a+b+c)/21;
        System.out.print("CGPA:"+d);
        
        as.close();
	}

}
