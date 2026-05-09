package Practice9;

class employees{   // there cannot be same class name in package (Practice_8)
	private int id;
	private String name;

	public void setName(String n)	{
		  name=n;	
		}
	
	public String getName() {
		return name;
	}
	
	public void setid(int m)	{
		 this.id=m;	
		}
	
	public int getid() {
		return id;
	}

}
public class access_modifiers_getter_setter {

	public static void main(String[] args) {
	employees fame=new employees();
	
	fame.setName("hitesh");
	System.out.println(fame.getName());
	
	fame.setid(3);
	System.out.println(fame.getid());
	
	}
}
