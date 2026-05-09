package Advance_Java;
interface a{
	 void m() ;
}

class bob{      // we can make anonymous class by extending abstract class also.
	void q() {
		System.out.println("q1");
	}
}
public class AnonymousClass {

	public static void main(String[] args) {
 // 1) Anonymous class implementing interface
        a obj = new a() {
            @Override
            public void m() {
                System.out.println("m");
            }
        };
        obj.m();

 // 2) Anonymous class extending class
        bob ob = new bob() {
            @Override
            public void q() {
                System.out.println("q2");
            }
        };
        ob.q();

     //  2.1)
        // Calling custom method using anonymous object
        new bob() {
            void f() {
                System.out.println("f");
            }
        }.f();  //This works because you don’t store it in an bob reference — you just create the object and immediately call its extra method.
    
     //  2.2)
//        bob eu=new bob() {        //Not Possible
//            void f() {
//                System.out.println("f");
//            }
//        }.f();
        
// 3)
        
    // 3.1)
        // Calling custom method using extending anonymous object
       var oob= new a() {
            void muu() {
                System.out.println("asdf");
            }

			@Override
			public void m() {
				System.out.println("adf");
			}
        };
        oob.muu();
        oob.m();
        
    // 3.2)
         new a() {
            void muu() {
                System.out.println("bsdf");
            }

			@Override
			public void m() {
				System.out.println("bdf");
			}
        }.muu();
        // obj.m();   // what it will print "df" or "m"
        
     // 3.3)   Error!!
        /*a ox=new a() {
            void muu() {
                System.out.println("sdsrfrfdf");
            }

			@Override
			public void m() {
				System.out.println("dyeedf");
			}
        }
        ox.muu();
        ox.m();
        */
	}

}
