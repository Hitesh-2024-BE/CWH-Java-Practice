package Practice11;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

class Animal{
	void main() {
		System.out.println("Animal : ");
	}
	void d() {
		
	}
}
class dog extends Animal{
	@Override
	void d() {
		System.out.println("Dog");
	}
}
class cat extends Animal{
	@Override
	void d() {
		System.out.println("Cat");
	}
}

public class polymorphism2 {

	public static void main(String[] args) {

		Animal o=new dog();
		o.main();
		o.d();
		o=new cat();
		o.d();
	
// 2) Learn in advance java		
		List<String> list = new ArrayList<>();
		list = new LinkedList<>();

	}
}
