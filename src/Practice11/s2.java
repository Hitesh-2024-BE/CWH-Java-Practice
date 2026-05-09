package Practice11;
class FountainPen extends Pen{

	@Override
	public void write() {
		System.out.println("write");
	}

	@Override
	public void refill() {
		System.out.println("refill");
	}
	
    public void changenib() {
		System.out.println("changenib");
	}
	
}
public class s2 {

	public static void main(String[] args) {
		FountainPen obj = new FountainPen();
		obj.write();
		obj.refill();
		obj.changenib();
		}
}
