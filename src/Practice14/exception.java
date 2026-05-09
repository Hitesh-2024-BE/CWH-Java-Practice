package Practice14;

import java.util.Scanner;

class myexcep extends Exception{

	@Override
	public String toString() {
		return "I am str";
	}
	@Override
	public String getMessage() {
		return "I am msg";
	}
}
public class exception {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in); 
		System.out.println("Enter number (less than 9)");
		int a=sc.nextInt();
		if(a<9) {
			try {
				System.out.println("Enter c ");
				int c=sc.nextInt();
				System.out.println("Enter b (enter 0) ");
				int b=sc.nextInt();
				int div=c/b;
				System.out.println("c/b: "+div);
			}
			catch(Exception e){             // using nested try & catch
				try {
					//throw new ArithmeticException();     // try this also boy!!
					throw new myexcep();
				}
				catch(Exception f){
					System.out.println(f.toString());
					System.out.println(f.getMessage());
					System.out.println(e.getMessage());
					System.out.println(e);
					f.printStackTrace();
					e.printStackTrace();
				}
			}
		}
	}
}
