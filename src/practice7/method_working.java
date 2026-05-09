package practice7;

public class method_working {
	static void arr(int arks[]) {
		int s=arks[1]=5;
		System.out.println("marks[1] value in static class: "+s);
	}
	
	 void num(int a) {
		int x=99;
		System.out.println("x in static class: "+x);
	}
	public static void main(String[] args) {
	 int []marks= {49,70,62,39,47};
	 arr(marks);                  //element in original arr (int [] marks) will also change
	 System.out.println("marks[1] value in original marks array: "+marks[1]);
     
	 int x=4;   //copy is send to num() therefore not change in x
	 method_working z=new method_working();
	 z.num(x);
	 System.out.println("real x value: "+x);
	 
	}

}
