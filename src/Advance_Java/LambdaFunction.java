package Advance_Java;

// Lambda fun can be only used in FunctionalInterface
@ FunctionalInterface
interface op{
	void swing(int a);
}
public class LambdaFunction {

	public static void main(String[] args) {
		op obj=(a)->{
			System.out.println("Value is: "+a);
		};
		obj.swing(9);
	}

}
