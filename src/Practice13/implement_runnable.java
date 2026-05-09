package Practice13;
class Ta implements Runnable{
	@Override
	public void run(){
		int i=0;
		while(i<500){
			System.out.println("hii");
			i++;
		}
	}
}
class Ya implements Runnable{
	@Override
	public void run(){
		int i=0;
		while(i<500) {
			System.out.println("Bhai");
			i++;
		}
	}
}

public class implement_runnable {

	public static void main(String[] args) {
	 Ta bullet1= new Ta();
	 Thread gun1=new Thread(bullet1);
	 
	 Ya bullet2= new Ya();
	 Thread gun2=new Thread(bullet2);
	 
	 gun1.start();
	 gun2.start();
	}

}
