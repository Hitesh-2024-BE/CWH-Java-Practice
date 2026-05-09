package practice10;
class Rectangle{  
	private int a;
	private int b;
	public Rectangle(int l,int b) {
		this.a=l;
		this.b=b;
	}
	/*public int seta(int a) {   //no setters are used cuz constructer is present.
		return a;
	}*/
	public int getaa() {
		return a;
	}
	public int geta() {
		System.out.println("Length of rec: "+a);
		return a;
	}
	
	public int getbb() {
		return b;
	}
	public int getb() {
		System.out.println("Breadth of rec: "+b);
		return b;
	}
	public void arear() {
		System.out.println("Area of rec: "+a*b);
	}
}
class Cuboid extends Rectangle{
	private int c;
	public Cuboid(int a,int b,int c) {
		super(a,b);
		this.c=c;
	}
		int a=getaa();
		int b=getbb();
	    @Override
		public int geta() {
			System.out.println("Length of cuboid: "+a);
			return a;
		}
		@Override
		public int getb() {
			System.out.println("Breadth of cuboid: "+b);
			return b;
		} 
		public void getc() {
			System.out.println("Width of cuboid: "+c);
		}
		
	public void volr() {
		 System.out.println("Vol of cuboid: "+a*b*c);
	}
}
public class s2 {

	public static void main(String[] args) {
		int l=4;
		int b=7;
		int w=9;
		Rectangle oj =new Rectangle(l,b);
		Cuboid obj=new Cuboid(l,b,w);
		oj.geta();
		oj.getb();
		oj.arear();
		System.out.println();
        obj.geta();
        obj.getb();
        obj.getc();
        obj.volr();
	}

}
