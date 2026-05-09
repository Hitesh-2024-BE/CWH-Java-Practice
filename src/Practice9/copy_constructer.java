package Practice9;
class book{
	String title;
	int id;
	public book(String t ,int i){
		title=t;
		id=i;
	}
	public book(book b) {
		id=b.id;
		title=b.title;
	}
	public void show() {
		System.out.println("Title: "+title);
		System.out.println("id: "+id);
		System.out.println();
	}

}
public class copy_constructer {

	public static void main(String[] args) {
		book o1=new book("Golang", 6 );
		book o=new book(o1);
		o1.show();

		o.show();
		
		o.id=99;
		o.show();
	}

}
