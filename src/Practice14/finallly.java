package Practice14;

public class finallly {

	public static void main(String[] args) {
		int a=7,b=3;
		while(true) {
			try {
				int c=a/b;
				System.out.println("7/3= "+c);
			}
			catch(Exception e){
				System.out.println(e);
				break;
			}
			finally {             //it will always run when error is thrown
				System.out.println("value of b: "+b);
				b--;
			}
		}
	}

}
