package Practice8;

import java.util.Scanner;

class sum{
    int salary;
	String name;
	public int getSalary(){
		return salary;
	}
	public String setName(String n) {
		name=n;
		return name;
	}
	public String getName() {
		System.out.println("Name is: "+name);
		return name;
	}
}

public class s1 {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
     sum obj=new sum();
     
     System.out.print("Set name: ");
		String n=sc.nextLine();
		
    obj.salary=78;
    obj.setName(n);
    
     int d=obj.getSalary();
     System.out.println("Salary: "+d);
     
     obj.getName();
	}

}
