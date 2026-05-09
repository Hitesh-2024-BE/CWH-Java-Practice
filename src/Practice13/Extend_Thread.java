package Practice13;
class T extends Thread{
	@Override
	public void run(){
		int i=0;
		while(i<500) {
			System.out.println("hii");
			i++;
		}
	}
}
class Y extends Thread{
	@Override
	public void run(){
		int i=0;
		while(i<500) {
			System.out.println("Bhai");
			i++;
		}
	}
}
public class Extend_Thread {

	public static void main(String[] args) {
		T t1=new T();
		Y t2=new Y();
		t1.start();
		t2.start();
	}

}
