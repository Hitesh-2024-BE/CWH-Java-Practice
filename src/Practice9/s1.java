package Practice9;

class cylinder{
	private int radius;
	private int height;
	
	public int setradius(int r) {
		radius=r;
		return radius;
	}
	public int setheight(int h) {
		height=h;
		return height;
	}
	public void getradius() {
		System.out.println("Radius: "+radius);
	}
	public void getheight() {
		System.out.println("Height: "+height);
	}
	public void surarea() {
		System.out.println("surface area of cylinder: "+4*Math.PI*Math.pow(radius,2));
	}
}
public class s1 {

	public static void main(String[] args) {
	cylinder obj=new cylinder();
	obj.setradius(9);
	obj.setheight(32);
	obj.getheight();
	obj.getradius();
	obj.surarea();
	}

}
