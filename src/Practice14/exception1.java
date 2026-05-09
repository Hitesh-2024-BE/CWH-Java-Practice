package Practice14;

import java.util.Scanner;

class myexception extends Exception{

	@Override
	public String getMessage() {
		return "I am msg";
	}
	
	/*@Override                  //do this method comment and de-comment
	public String toString() {
		return "I am str";
	}*/
}
public class exception1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in); 
		System.out.println("Enter");
		int a=sc.nextInt();
		if(a<9) {

			try {
				//throw new ArithmeticException();
				throw new myexception();
			}
			catch(Exception f){
				System.out.println(f.toString());
				System.out.println(f.getMessage());
				System.out.println(f);
				f.printStackTrace();
			}
		}
	}
}

