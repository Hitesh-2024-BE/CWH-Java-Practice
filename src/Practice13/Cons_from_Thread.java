package Practice13;
class Togi extends Thread{
	public Togi(String name) {
		super(name);
	}
	@Override
	public void run(){
		int i=0;
		while(i<100) {
			System.out.println("hii");
			i++;
		}
	}
}
public class Cons_from_Thread {

	public static void main(String[] args) {
		Togi o=new Togi("fame");
		o.start();
		System.out.println("The id of the thread is: "+o.getId());
		System.out.println(o.getName());
	}

}
