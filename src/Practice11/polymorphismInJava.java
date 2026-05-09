package Practice11;
abstract class association1{
	public association1() {
		System.out.println("Features of phone: ");
	}
	public void hello(){
		System.out.println("ram ram");
	}
	abstract public void ringtone();
	abstract public void calling();
	}
interface h{
	public void run();
	public void ring();
}
class apple1 implements h{
//class apple1 extends association1{ //concrete class
	//@Override
	public void ringtone() {
		System.out.println("GM");
	}
	public void calling() {
		System.out.println("Kkrh");
	}
	public void poly() {
		System.out.println("This is polymorphism");
	}
	@Override
	public void run() {
		System.out.println("run");
	}
	@Override
	public void ring() {
		System.out.println("ring");
	}
}
 
public class polymorphismInJava {

	public static void main(String[] args) {
		//association1 obj = new apple1();  //dynamic method dispatch
		h obj = new apple1(); 
		//obj.hello();  //only methods from association1 can be only called This is polymorphism
		//obj.ringtone();
		//obj.calling();
		obj.run();
		obj.ring();
		//obj.poly();	-->throw exception
	}

}
