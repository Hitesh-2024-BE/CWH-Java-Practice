package practice7;

public class s7 {
	static void patt(int n) {
		if(n!=0) {
			for(int j=n;j>=0;j--) {
		patt(n-j);
		 		 for(int i=1;i<=n;i++) {
			 System.out.print("*");
		 }
		 System.out.print("");
		}}
	
	}
	public static void main(String[] args) {
		patt(3);
	}

}
