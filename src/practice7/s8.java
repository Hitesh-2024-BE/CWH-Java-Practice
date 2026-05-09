package practice7;

public class s8 {
	static void patt(int n) {
		if(n!=0) {
		 for(int i=1;i<=n;i++) {
			 System.out.print("*");
		 }
		 System.out.println(" ");
		 patt(n-1);
		}
	}
	public static void main(String[] args) {
		patt(4);
	}

}
