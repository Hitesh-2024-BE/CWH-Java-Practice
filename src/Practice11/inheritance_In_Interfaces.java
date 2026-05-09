package Practice11;
interface base1{
	public void metho1();
	public void metho2();
}
interface base2 extends base1{
	public void metho3();
	public void metho4();
}
class child1 implements base2{

	@Override
	public void metho1() {
		 System.out.println("method1");
	}

	@Override
	public void metho2() {
		 System.out.println("method2");
	}

	@Override
	public void metho3() {
		 System.out.println("method3");
	}

	@Override
	public void metho4() {
	  System.out.println("method4");
	}

}
public class  inheritance_In_Interfaces{

	public static void main(String[] args) {
		child1 obj= new child1();
		obj.metho1();
		obj.metho2();
		//obj.metho3();
		obj.metho4();
	}
}