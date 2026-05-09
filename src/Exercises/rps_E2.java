package Exercises;

import java.util.Random;
import java.util.Scanner;

public class rps_E2 {

		public static void main(String[] args) {
			Scanner sc= new Scanner(System.in);
			System.out.println("Stone(0) Paper(1) Scissor(2)");
			System.out.print("Enter: ");
			int b=sc.nextInt();
			
			 Random r= new Random ();
			 int a=r.nextInt(3);
			 System.out.println("Computer: "+a);
			 
			 int c=b-a;
			 if(b==a) {
				 System.out.println("Tie");
			 }
			 else if(c==-2 || c==1 ) {
				 System.out.println("Win");
			 }
			 else if(c==-1 || c==2) {
				 System.out.println("Lose");
			 }
			 else {
				 System.out.println("Enter a valid number");
			 }
			 sc.close();
	}

}
