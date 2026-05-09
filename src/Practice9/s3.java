package Practice9;
class s{
	private int radius;
	private int height;
	
	public s(int r,int h) {
		radius=r;
		height=h;
	}
	public void radius() {
		System.out.println("Radius: "+radius);
	}
	public void height() {
		System.out.println("Height: "+height);
	}
}
public class s3 {

	public static void main(String[] args) {
	  s obj=new s(5,9);
	  obj.radius();
	  obj.height();
	}

}
