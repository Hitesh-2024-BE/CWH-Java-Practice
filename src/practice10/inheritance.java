package practice10;

class base{
	int x;
	base(){
		System.out.println("😊🏋️‍♀️ super (parent)classes constructer will always will be called when when obj is given to child class");
	}
	public int getx() {
		return x;
	}
	public void setx(int x) {
		this.x=x;
	}

}
class Derived extends base{
int y;
	
	public int gety() {
		return y;
	}
	public void sety(int y) {
		this.y=y;
	}

}
public class inheritance {

	public static void main(String[] args) {
		base o=new base() ;
		o.setx(2);
		System.out.println("x from base class: "+o.getx());
		
		System.out.println();
		Derived obj=new Derived() ;
		obj.setx(23);
		System.out.println("x called from derived class: "+obj.getx());
		obj.sety(63);
		System.out.println("y from derived class: "+obj.gety());
		
	}

}
