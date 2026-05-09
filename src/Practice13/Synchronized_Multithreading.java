package Practice13;
class counter {
	int count;
	public synchronized void co() {   
		/*using Synchronized word ,parallel execution occurs without using it i.e.
		 *  t1.start();
			t1.join();
			
			t2.start();
			t2.join();
		 * sequentially execution occurs
		 */
		 count++;
	}
}
public class Synchronized_Multithreading {

	public static void main(String[] args) throws InterruptedException {
		counter c=new counter();
		
		Thread t1=new Thread(){     //operating threads without runnable
			@Override
			public void run() {
				for(int i=1;i<=1000;i++){
					c.co();}
			}
		};
		
		Thread t2=new Thread(new Runnable(){  //operating threads using runnable
			@Override
			public void run() {
				for(int i=1;i<=1000;i++){
					c.co();}
			}
		});
		
			t1.start();
			t2.start();
			
			t1.join();
			t2.join();
			
			System.out.println(c.count);
			
	}

}
