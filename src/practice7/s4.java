package practice7;

public class s4 {
    void pattern(int a) {
    	for (int i=a;i>=0;i--) {
    		for(int j=0;j<=i;j++) {
    			System.out.print("*");
    		}
    		System.out.println();
    	}
    }
	public static void main(String[] args) {
	 s4 obj=new s4();
	 obj.pattern(5);
	}

}
