package Exercises;
import java.util.Random;
import java.util.Scanner;

class game{
	private int noOfGuesses;
    int ran;
	int b;

	public int setnoOfGuesses() {
		return noOfGuesses;
	}
	
	public game() {
	Random r= new Random ();    
		 ran=r.nextInt(1,51);  // computer will guess from 1 to 50
	}

	public void takeUserInput() {
		Scanner sc =new Scanner(System.in);
		System.out.print("Guess number (between 1 to 50): ");
		 b=sc.nextInt();
	}
	
	public boolean isCorrectNumber() {
		 noOfGuesses++;
		if (b==ran) {
			if (b==ran) {
				System.out.println("Correct!!");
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
		System.out.println("Your score is: "+noOfGuesses);
	}
}
public class Game_E3 {

	public static void main(String[] args) {
		game obj=new game();
		boolean x=true;
		while(x) {
		obj.takeUserInput();
		x=obj.isCorrectNumber();
		System.out.println();
		}
		obj.getnoOfGuesses();
	}

}
