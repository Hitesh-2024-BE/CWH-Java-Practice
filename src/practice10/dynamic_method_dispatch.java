package practice10;
class phone{
	public void time() {
		System.out.println("Time is 4:00 a.m. ");
	}
	public void types() {
		System.out.println("Button wala phone");
	}
}
class smartphone extends phone{
	@Override
	public void types() {
		System.out.println("Smartphone ");
	}
	public void bgmi(){
		System.out.println("Lets play bgmi!!");
	}
}
public class dynamic_method_dispatch {

	public static void main(String[] args) {
		phone obj =new smartphone();
		//smartphone oj =new phone();     //not allowed
		obj.types();
		//obj.bgmi();   //not allowed
		obj.time();
		
	}

}
