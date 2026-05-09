package practice7;

public class s5 {

	static int fibnocci(int n){
		if(n==2 || n==1) {
			return(n-1);
		}
		else {
			return (fibnocci(n-2)+fibnocci(n-1));
		}
	}
	public static void main(String[] args) {
		int a=123;
		System.out.println("Fibnocci series");
		for(int i=1;i<=a;i++) {
			System.out.print(fibnocci(i)+" ");
		}
	}

}
