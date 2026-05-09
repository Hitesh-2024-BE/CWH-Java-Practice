package Practice11;

interface MyCamera{
	void takeSnap();
	void recordVedio();
	private void greet() {  // it can be accessed only in interface
		System.out.println("G.M");
	}
	default void record4KVedio() {   //if default fun. is not implemented in other class it will not throw error
		greet();
		System.out.println("Recording 4K vedio");
	}
}
interface MyWifi{
	String[] getNetworks();
	void connectToNetwork(String network);
}
class MyCellPhone{
	void callNumber(int phoneNumber) {
		System.out.println("Calling "+phoneNumber);
	}

	void pickCall() {
		System.out.println("Connecting...");
	}
}
class MySmartPhone extends MyCellPhone implements MyWifi,MyCamera{

	@Override
	public void takeSnap() {
		System.out.println("Taking Snap");
	}

	@Override
	public void recordVedio() {
		System.out.println("Recording Vedio");
	}

	/*@Override
	public void record4KVedio() {
		//System.out.println("Taking snap and Recording Vedio in 4K");
	}     */

	@Override
	public String[] getNetworks() {
		System.out.println("Now available networks are: ");
		String[] networkList= {"Y100","A31","Kkrh"};
		return networkList;
	}

	@Override
	public void connectToNetwork(String network) {
		System.out.println("Connecting to "+network);
	}

}
public class default_methods {

	public static void main(String[] args) {
		MySmartPhone obj=new MySmartPhone();
		// obj.greet();  //throw error as private fun in other class can't be accessed directly
		obj.record4KVedio(); 
		obj.callNumber(9049);
		String [] arr=obj.getNetworks();
		for (String i: arr) {
			System.out.println(i);
		}
		System.out.println();
		obj.connectToNetwork(arr[1]);
	}

}
