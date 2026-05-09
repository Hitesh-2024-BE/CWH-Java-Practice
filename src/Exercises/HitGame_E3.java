package Exercises;
import java.util.Random;
import java.util.Scanner;

class game1{
	private int noOfGuesses;
    int ran;
	int b;

	public int setnoOfGuesses() {
		return noOfGuesses;
	}
	
	/*public game1() {
	//Random r= new Random ();      //if it will be inside, num guessed by comp. will always be same.
		 ran=r.nextInt(1,51);  // computer will guess from 1 to 50
	}*/

	public void takeUserInput() {
		Scanner sc =new Scanner(System.in);
		System.out.print("Guess number (between 1 to 50): ");
		 b=sc.nextInt();
	}
	
	public void takeCompInput() { 
		Random r=new Random();
		ran=r.nextInt(1,51);  // computer will guess from 1 to 50
		System.out.println("Number guess by computer: "+ran);
	}
	
	public boolean isCorrectNumber() {
		 noOfGuesses++;
		if (b==ran) {
			if (b==ran) {
				System.out.println("Correct");
			}
			return false;
		}
		else if(b!=ran) {
		 if(b>ran) {
			System.out.println("Number guessed is big");
		}
		else if(b<ran) {
			System.out.println("Number guessed is small");
		}
		}
		 return true;
	}
	
	public void getnoOfGuesses() {
		System.out.println("No. of Guesses is: "+noOfGuesses);
	}
}
public class HitGame_E3 {

	public static void main(String[] args) {
		game1 obj=new game1();
		boolean x=true;
		while(x) {
		obj.takeUserInput();
	    obj.takeCompInput();
		x=obj.isCorrectNumber();
		obj.getnoOfGuesses();
		System.out.println();
		}
	}
}