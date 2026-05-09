package Practice11;
//in interface all method are abstract.In class there are concrete and abstract class both.
interface bikeWorking{
	 int a=96;  // it is final by default
	static void nam() {       //cannot be overridden. owned by interface only
		System.out.println("Hero bike");
	}
	void applybreak(int decrement);
	
	void speedup(int increment);
}
interface bikeProperties{
	void height(int h);
	void tyre (int t);
}
class hero implements bikeWorking,bikeProperties{   //multiple inheritance
	//public int a=76;
	void horn() {
		System.out.println("pooo!!");
	}
	@Override
	public void applybreak(int decrement) {
		System.out.println("applying break by "+decrement);
	}
	@Override
	public void speedup(int increment) {
		System.out.println("speeding up by "+increment);
	}
	@Override
	public void height(int h) {
		System.out.println("height of bike is: "+h);
	}
	@Override
	public void tyre (int t) {
		System.out.println("thickness of tyres is: "+t);
	}
}
public class interfac {
public static void main(String[] args) {
	bikeWorking.nam();
		hero obj=new hero();
		//you can create properties in interface
		System.out.println("a: "+obj.a);
		//you cannot modify properties in interface as they are final
		  /*  obj.a=434;
		    System.out.println("a: "+obj.a);  */
		obj.horn();
		obj.applybreak(1);	
		obj.speedup(20);
		obj.height(4);
		obj.tyre(2);
	}
}
