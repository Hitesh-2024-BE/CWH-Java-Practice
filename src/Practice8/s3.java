package Practice8;

class square{
	int s;
	public void side () {
		System.out.println("Side of square is:"+s);
	}
	public void perimeter() {
		int par=4*s;
		System.out.println("Perimeter of square is: "+par);
	}
	public void area() {
		System.out.println("Area of square is: "+s*s);
	}
}
public class s3 {

	public static void main(String[] args) {
		square obj=new square();
	obj.s=6;
	obj.side();
	obj.perimeter();
    obj.area();
	}

}