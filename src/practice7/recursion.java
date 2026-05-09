package practice7;

public class recursion {
	static int recursion(int w) { // recursion only works for void function
	if(w==0 || w==1) {
		return 1;
	}
	else {
		return w* recursion(w-1);
	}
	 
	}
	public static void main(String[] args) {
		System.out.println("Factorial is: "+recursion(5));
	}

}
