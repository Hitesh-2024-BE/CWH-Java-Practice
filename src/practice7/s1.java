package practice7;

public class s1 {
    void multip(int q) {
     for(int i=1;i<=10;i++)	{
    	  System.out.printf("%dx%d="+q*i,q,i);
    	  System.out.println();
     }
   }
	public static void main(String[] args) {
	s1 obj=new s1();
	 obj.multip(7);
	}

}
