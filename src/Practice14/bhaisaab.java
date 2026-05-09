package Practice14;

public class bhaisaab {

	public static void divide(float a,float b) {
		float r=a/b;
		System.out.println("division: "+r);
	}
	public static void main(String[] args) {
		try {
			divide(4,0);
		}
		catch(Exception e) {
			System.out.println("aare bhai bhai bhai .....");
		}
	}

}
