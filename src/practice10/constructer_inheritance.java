package practice10;

class base1{
	public base1(){
		System.out.println("I'm constructer of base");
	}
    base1(int x){
    	System.out.println("I'm overloaded constructer of base with "+x);
    }
	
}
class Derived1 extends base1{
	Derived1(){
		System.out.println("I'm constructer of derived");
	}
	
	Derived1(int b){
		System.out.println("I'm overloaded constructer of derived with: "+b);
	}

	Derived1(int a,int b){
		super(a);  //1st super(a) will send value to base cons and cons of base will run 1st
		System.out.println("I'm overloaded constructer of derived with "+b);
	}

}
class childOfDerived extends Derived1{
	childOfDerived(){
		System.out.println("I'm constructer of childOfDerived");
	}
	childOfDerived(int a){
		System.out.println("I'm constructer of childOfDerived "+a);
	}
	childOfDerived(int a,int b){
		super(a); 
		System.out.println("I'm overloaded constructer of childOfDerived with "+b);
	}
	childOfDerived(int a,int b,int c){
		super(a,c);  
		System.out.println("I'm overloaded constructer of childOfDerived with "+b);
	}
	
}
public class constructer_inheritance {

	public static void main(String[] args) {
		Derived1 obj=new Derived1(6);
		System.out.println();
		 childOfDerived o=new  childOfDerived(4,7,6);
		 System.out.println();
		 childOfDerived oj=new  childOfDerived(73,36);
		 System.out.println();
		 childOfDerived ob=new  childOfDerived(36);

	}

}
