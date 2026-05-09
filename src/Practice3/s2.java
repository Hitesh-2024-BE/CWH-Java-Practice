package Practice3;

public class s2 {

	public static void main(String[] args) {
	
		String a="hey       you are mysterious killa dude";
		
		int b=a.indexOf("   ");
		System.out.println(b);
		
		if(b!=-1){
		 System.out.println("String consists of more than single space");}
		else{
			 System.out.println(a);
		 }
	}

}
