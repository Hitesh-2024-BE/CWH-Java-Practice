package practice10;
class circle{
	 int radius;                      
	circle(int r){
		 radius=r;
	}
	public void area() {
		System.out.println("Area of circle: "+Math.PI*radius*radius);
	}
}
class cylinder extends circle{
	int height;
	cylinder(int r,int h){
		super(r);
		height=h;
	}
	public void areacy() {
		double c=(double) (2*(Math.PI*radius*height+Math.PI*radius*radius));
		System.out.println("Area of cylinder: "+c);
	}
}
public class s1 {

	public static void main(String[] args) {
		cylinder obj= new cylinder(6,9);
		obj.area();
		obj.areacy();
	}
}
