package practice10;
class a{
	public void animal(){
		System.out.println("animal in class a");
	}
}
	class ba extends a{
		@Override   // good practice to write this during overriding. If overriding is'nt happening it shows error
		public void animal(){ // in overriding it should be same as parent method no extra parameters like {public void animal(int c)}
			System.out.println("ani in class b");
		}	
	}
public class overriding {

	public static void main(String[] args) {
	ba obj=new ba();
	obj.animal();
	}

}
