package Practice13;
class Yoyo extends Thread{
	public Yoyo(String n) {
		super(n);
	}
	@Override
	public void run(){
		int i=0;
		while(i<1000) {
			System.out.println(this.getName()+" Bhai");  //Thread.currentThrsead().getName()
			i++;
		}
	}
}
public class thread_priority {

	public static void main(String[] args) {
		Yoyo T1=new Yoyo("hit");
		Yoyo T2=new Yoyo("par (important)");
		Yoyo T3=new Yoyo("san");
		Yoyo T4=new Yoyo("paw");
		T2.setPriority(Thread.MAX_PRIORITY);  //more priority is given while running threads
		T4.setPriority(Thread.MIN_PRIORITY);
		T3.setPriority(Thread.MIN_PRIORITY);
		T1.start();
		T2.start();
		T3.start();
		T4.start();
	}
}
