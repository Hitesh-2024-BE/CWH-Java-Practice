package Advance_Java;
/**
 * this is one liner description
 * kya bolti public !! <p>This is new paragraph</p>
 * @author Hitesh
 * @since 2006
 * @version 2.0
 * @see <a href="https://docs.oracle.com/javase/8/docs/api/java/util/LinkedList.html">click</a>
 */
public class JavaDocs_TAGS{
	/**
	 * @throws Exception how
	 * @param a integer 'a'
	 * @return this method is returning value 
	 */
	public int m(int a) throws Exception {
		System.out.println("Value is: "+a);
		if(a==0) {
			throw new Exception();
		}
		return a;
	}
	/**
	 * Mei main method hoon 
	 * @deprecated System This method is deprecated
	 * @throws Exception
	 * @param args h uhuguu uy
	 */
	public static void main(String[] args) {
// java tags cannot be used in static void main class
		System.out.println("This is me");
	
	}

}
