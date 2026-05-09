package practice7;

public class s3 {
    static int add(int s) {
    	if(s==0) {
    		return 0;
    	}
    	else {
     return s+add(s-1);
    	}
    }
	public static void main(String[] args) {
		int a=7;
		System.out.printf("addition of %d is: "+add(a),a);
	}

}
