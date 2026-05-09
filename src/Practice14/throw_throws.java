package Practice14;
class Negaexcept extends Exception{

	@Override
	public String toString() {
		return "Radius cannot be negative";
	}
	@Override
	public String getMessage() {
		return "Radius cannot be negative";
	}
	public void rom() throws ArithmeticException {
		System.out.println("Jadoo 👽");
	}
}

public class throw_throws {
	public static void areaOfCirc(int a) throws Negaexcept { 
		//if throws is written it is compulsory to use try & catch . it makes easy to programmer
		if(a<0) {
			throw new Negaexcept();
		}
		double r=Math.PI*a*a;
		System.out.println("area Of Circle: "+r);
		System.out.println("throws Negaexcept");
	}

	public static void divide(int a,int b) throws ArithmeticException {
		int r=a/b;
		System.out.println("division: "+r);
	}

	public static void main(String[] args) {

		try {
			divide(4,0);
		}
		catch(Exception e) {
			System.out.println("aare bhai bhai bhai .....");
			System.out.println();
		}

		try {
			areaOfCirc(-5);
		} catch (Negaexcept e) {   //jadoo is possible bec using "Negaexcept" except of "Exception"
			System.out.println(e.getMessage());
			System.out.println(e.toString());
			e.rom();
			e.printStackTrace();
		}
	}
}
