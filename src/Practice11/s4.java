package Practice11;
abstract class Telephone{
	abstract public void ring();
	abstract public void lift();
	abstract public void disconnect();
	}
class SmartTelephone extends Telephone{
@Override
	public void ring() {
	System.out.println("ring");	
	}
@Override
	public void lift() {
	System.out.println("lift");
	}
@Override
	public void disconnect() {
		System.out.println("disconnect");
	}
public void yt() {
	System.out.println("Youtube");
}
	
}
public class s4 {

	public static void main(String[] args) {
		Telephone obj =new SmartTelephone();
		obj.disconnect();
		obj.lift();
		obj.ring();
	}

}
