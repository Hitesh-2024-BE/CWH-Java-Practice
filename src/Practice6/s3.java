package Practice6;

import java.util.Scanner;

public class s3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Number of students: ");
		int b=sc.nextInt();
     float []a=new float[b];
     float c=0;
     for(int i=0;i<b;i++) {
    	 System.out.print("Enter marks of roll no. "+(i+1)+" : ");
    	a [i]=sc.nextFloat();
    	c+=a[i];
     }
     System.out.println("average marks in physics is: "+(c/b));
     sc.close();
	}

}
