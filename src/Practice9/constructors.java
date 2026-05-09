package Practice9;

		class employee{  
			private int id;
			private String name;

			public employee(){     //constructor
				id=987;
				name="Money $$";
			}
			
			public employee(int x) {   //constructor overloading
				id=x;
				name=" ;-) ";
			}
			
			public void setName(String n)	{ name=n;	}
			public String getName() {	return name;}
			public void setid(int m)	{ this.id=m;	}
			public int getid() {return id;}
		}
		
public class constructors {
			public static void main(String[] args) {
				
			employee fame=new employee(90);  //constructor overloading
			//employee fame=new employee();  // when obj is given to class. Constructer will run automatically first
			
			System.out.println(fame.getName());  //more priority is given to getter&setter than constructer
			System.out.println(fame.getid());
			
			}
		}
	
