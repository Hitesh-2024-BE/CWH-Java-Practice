package Practice13;
class Titu extends Thread{
	@Override
	public void run(){
		int i=0;
		while(i<500) {
			System.out.println("hii");
			i++;
		}
	}
}
class Yay extends Thread{
	@Override
	public void run(){
		int i=0;
		while(i<1000) {
			System.out.println("Bhai");
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			i++;
		}
	}
}
public class Thread_methods {
    public static void main(String[] args) {
		Titu t1=new Titu();
		Yay t2=new Yay();
		t1.start();
		/* try {
			t1.join();           //this method will first run all titu msg then yay msg
		} catch (InterruptedException e) {
			System.out.println(e);
		}  */

		t2.start();
	}
}
