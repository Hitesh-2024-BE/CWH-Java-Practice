package Practice9;
// 1)  private class calling from other class 

 /*   class activa {
    int a;
    String name;

    // private constructor
    private activa(String name) {
        a = 2;
         this.name= name;
        System.out.println(a + "  " + name);
    }

    // Using Static factory method to create objects
    public static activa getObject(String aam) {
        return new activa(aam); // constructor is private but accessible here
    }
}

public class private_construct0r {
    public static void main(String[] args) {
        // call the factory method instead of new activa()
    	activa obj = activa.getObject("5G");  
    }
}
*/

//2) calling private constructer from same class 
//For calling private constructer from same class cons should be of main class
public class private_construct0r {
	private_construct0r (){
		System.out.println("Ooye");
	}
    public static void main(String[] args) {
    	
    	private_construct0r obj =new private_construct0r();  
    }
}