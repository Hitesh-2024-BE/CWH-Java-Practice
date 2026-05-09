package Practice13;

import java.lang.Thread.State;

class gg extends Thread{
	@Override
	public void run(){
		int i=0;
		while(i<50) {
			System.out.println("Gully Gang");
			i++;
		}
	}
}
class br extends Thread{
	@Override
	public void run(){
		int i=0;
		while(i<50) {
			System.out.println("Bantai Records");
			i++;
		}
	}
}
public class s5 {

	public static void main(String[] args) {
		gg t1=new gg();
		br t2=new br();
		Thread w=Thread.currentThread();
		System.out.println("current thread object: "+w);
		
		t1.start();
		State t=Thread.currentThread().getState();
		System.out.println(t);
		
		t2.start();
		String p=Thread.currentThread().getName();
		System.out.println("Name of current thread: "+p);
	}

}
