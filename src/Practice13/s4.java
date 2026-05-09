package Practice13;
class ul extends Thread{
	@Override
	public void run(){
		int i=0;
		while(i<20) {
			System.out.println("hii");
			i++;
		}
	}
}
class bl extends Thread{
	@Override
	public void run(){
		int i=0;
		while(i<500) {
			System.out.println("Bhai");
			i++;
		}
	}
}
public class s4 {

	public static void main(String[] args) {
		ul t1=new ul();
		bl t2=new bl();
		System.out.println(t1.getState());  //Thread before running will be:- New
		t1.start();
		System.out.println(t1.getState());  //Thread after running will be:- Runnable
	}

}
