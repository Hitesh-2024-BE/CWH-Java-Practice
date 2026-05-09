package practice10;

class d{
	 d(){
		System.out.println("d");
	}
}
class b extends d{
	 b(){
		System.out.println("b");
	}
}
class c extends b{
	 c(){
		System.out.println("c");
	}
}
public class s5 {

	public static void main(String[] args) {
		c o=new c();
		
	}

}
