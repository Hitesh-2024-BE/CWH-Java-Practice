package practice7;

public class s6 {
	static void patt(int n,int m,int ...arr) {
	  float a=(n+m);
	  for(int b:arr) {
		  a+=b;
	  }
	  a=a/(arr.length+2);
	System.out.println("Average of numbers is: "+a);
	}

	public static void main(String[] args) {
	 patt(3,75,9,54,2,3,3,68,0,43,34);

	}

}
