package Practice11;

//1. Access parent class variable
class Parent {
    int x = 100;
}
class Child extends Parent {
    int x = 200;
    void display() {
        System.out.println(super.x);  
// Access parent x
        System.out.println(this.x);   
// Access current x
    }
}

//2. Call parent class method
class Parent2 {
    void show() {
        System.out.println("Parent class show()");
    }
}
class Child2 extends Parent2 {
    void show() {
        super.show();  // Calls parent class method
        System.out.println("Child class show()");
    }
}

//3. Call parent class constructor
class Parent3 {
    Parent3() {
        System.out.println("Parent Constructor");
    }
}
class Child3 extends Parent3 {
    Child3() {
        super();  // Calls parent constructor (must be first line)
        System.out.println("Child Constructor");
    }
}
public class super_keyword {

	public static void main(String[] args) {
		Child3 obj=new Child3();
		System.out.println();
		
		Child2 oj=new Child2();
		oj.show();
		System.out.println();
		
		Child ob=new Child();
		ob.display();
	}

}
