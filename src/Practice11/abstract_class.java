package Practice11;
// abstact provides standard rules for eg:-association of phones making rule what should be there in phone like calling,setting,ringtone,etc

abstract class association{
	public association() {
		System.out.println("Features of phone: ");
	}
	public void hello(){
		System.out.println("ram ram");
	}
	abstract public void ringtone();// ek abstract method puri class ko abstract banata hai
	abstract public void calling(); // obj cannot be made of abstract class
}
class apple extends association{ //concrete class
	@Override
	public void ringtone() {
		System.out.println("GM");
	}
	public void calling() {
		System.out.println("Kkrh");
	}
}
 abstract class moto extends association{
//all abstact method of parent class should be override, or it will show error therfore we will make class2(moto) abstract
	 @Override
	public void ringtone() {
		System.out.println("tur tur");
	}
}
abstract class vivo extends association{ 
// if no overriding is done of abstact method greet & free then we have to make child2 (vivo) abstract
	public void gully() {
		System.out.println("yoo");
	}
}
public class abstract_class {

	public static void main(String[] args) {
		association obj = new apple();  //dynamic method dispatch
		obj.hello();
		obj.ringtone();
		obj.calling();
	}

}
