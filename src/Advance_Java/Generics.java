package Advance_Java;

class gnerics <T1,Q1>{
	int val;
	private T1 asci;
	private Q1 asc;
	
	public gnerics(int val ,T1 asci,Q1 asc) {
		this.val=val;
		this.asci=asci;
		this.asc=asc;
	}
	public T1 getasci() {
		return asci;
	}
	public void setasci(int val,T1 asci) {
		this.val=val;
		this.asci=asci;
	}
	public Q1 getasc() {
		return asc;
	}
	public void setasc(Q1 asc) {
		this.asc=asc;
		System.out.println(asc);
	}
	
}
public class Generics {

	public static void main(String[] args) {
		// generics denotes which types of element (string, int) is used eg:<Integer>
		// when ele type is not same compile time error is produced
		/*  ArrayList s=new ArrayList();    //This will run string also and int also
		s.add("sd");
		s.add(34);
		s.add(4);
		System.out.println(s);
		*/
		gnerics <String,Integer> xo=new gnerics(2,"Dfvvgb",89);
		int v=xo.getasc();
		System.out.println(v);
		//xo.setasc("rg");  //if we change type from int to str , produce error 
	}

}
