package practice7;

public class variable_args {
	//1
    static void sum(int ...arr) {
    	int b=0;
    	for(int a:arr) {
    		b+=a;
    	}
    	System.out.println(b);
    }
    //2
    static int sums(int c,int ...arr) { //if programmer wants atleast one input by the user
    	int b=c;
    	for(int a:arr) {
    		b+=a;
    	}
    	return b;
    }
    
	public static void main(String[] args) {
		System.out.print("sum is: ");
		sum(234,3,45,44,5);
		
		System.out.println("sum :" + sums(12,8,87,3));

	}

}
