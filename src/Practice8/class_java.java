package Practice8;

 class employee{
	int salary;   //property
	String name;
	
	public void detail() //method
	{
		System.out.printf("Salary of %s is : "+salary,name);
		System.out.println();
	}
	
	public String ame() {  // when no syso is written
		return name;
	}
}
 
public class class_java {

	public static void main(String[] args) {
	 employee harry=new employee();// Instantiating a new employee class
	 employee fame=new employee();
	 
	 //setting attributes
	 harry.salary=8700;
	 fame.salary=6470;
	 harry.name="Harry";
	 fame.name="Fame";
	 
	 //printing attributes
	 System.out.println(harry.salary);
	 
	 harry.detail();
	 fame.detail();
	 
	 String naam=fame.ame();
	 System.out.println(naam);
	 
	}
}
