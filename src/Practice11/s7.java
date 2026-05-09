package Practice11;
class tv implements SmartTvremote{

	@Override
	public void click() {
		System.out.println("click");
	}

	@Override
	public void scroll() {
		System.out.println("scroll");
	}
	
}
public class s7 {

	public static void main(String[] args) {
		tv o=new tv();
		o.click();
		o.scroll();
	}

}
