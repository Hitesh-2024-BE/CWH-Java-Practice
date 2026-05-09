package Practice13;
class Q extends Thread{
	@Override
	public void run(){
		int i=0;
		while(i<50) {
			System.out.println("hii");
			i++;
		}
	}
}
class i extends Thread{
	@Override
	public void run(){
		int i=0;
		while(i<50) {
			System.out.println("Bhai");
			i++;
		}
	}
}
public class s3 {

	public static void main(String[] args) {
		Q t1=new Q();
		i t2=new i();
		//If priority is not set then getPriority() of t1 & t2 will be 5
		t1.setPriority(6);
	    t2.setPriority(2);
	    System.out.println(t1.getPriority());
		System.out.println(t2.getPriority());
		t1.start();
		t2.start();
	}

}