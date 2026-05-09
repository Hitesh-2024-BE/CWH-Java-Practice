package practice7;

public class java_methods {
	    //1
		static int hello(int a,int b) { // a,b are called parameters
			System.out.println(a+b);
			return 0;
		}
		//2
		static int hell(int d,int e) {
			int c=d-e;
			return c;
		}
		//3
		int hii(int g,int h) {
			int v=g-h;
			return v;
		}
		//4
		 static String boy(String q,String w) {
			String z= q+w;
			return z;
		}
		 //5
		 static void boys(String t,String u) {  //if using void, write syso inside else it will show error 
			 System.out.println(t+u);     //concatenation of two words
			}
        //6
		 int i=8;
		 
		public static void main(String[] args) {
		int c=hello(3,6);     // 3,6 are arguments. Arguments are Actual!
		
		System.out.println(c);  //it will print 0 bec. it is accessing return 0
		
		int b=hell(5,8);  //Static method calling
		System.out.println(b);
		
		System.out.println(hell(5,98));
		
		 java_methods obj= new java_methods(); //Non Static method calling 
		 int d=obj.hii(56,456);
		 System.out.println(d);
		 
		 String n=boy("hello ","world");
		 System.out.println(n);
		 
		 boys("yo","yo");
		 
		System.out.println(obj.i);
		
		}

}
