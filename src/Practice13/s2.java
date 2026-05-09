package Practice13;
class gm extends Thread{
	@Override
	public void run(){
		int i=0;
		while(i<500) {
			System.out.println("Good Morning");
			i++;
		}
	}
}
class wel extends Thread{
	@Override
	public void run(){
		int i=0;
		while(i<500) {
			System.out.println("Welcome");
			try {
				Thread.sleep(200);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			i++;
		}
	}
}
public class s2{

	public static void main(String[] args) {
		gm t1=new gm();
		wel t2=new wel();
		t1.start();
		t2.start();
	}
}
