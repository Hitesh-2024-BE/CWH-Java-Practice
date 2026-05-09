package practice7;

public class method_overloading {
	static void bhai() {
		System.out.println("Hello");
	}
	
	static void bhai(String a) {
		System.out.println("Hello "+a);
	}
	
	static void bhai(String a,String b) {
		System.out.println("Hello"+a+" & "+b);
	}
	public static void main(String[] args) {
		bhai();
		bhai("Nobita");
		bhai("Nate","Conor");
	}
}
