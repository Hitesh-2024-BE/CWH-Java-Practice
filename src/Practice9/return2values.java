package Practice9;
class sa{
    int radius;
	 int height;
	
	public int[] sam(int r,int h) {
		radius=r;
		height=h;
		return new int[] {radius,height};
	}
}
public class return2values {

	public static void main(String[] args) {
	sa o=new sa();
	int []a=o.sam(3,7);
	System.out.println(a[0]);
	System.out.println(a[1]);
	}
}
