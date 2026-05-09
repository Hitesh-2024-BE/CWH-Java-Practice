package Practice14;

import java.util.Scanner;
class myexcept extends Exception{

	@Override                 
	public String toString() {
		return "I am str";
	}
}
public class s4 {

	public static void main(String[] args) throws myexcept {
		boolean flag=true;

		Scanner sc=new Scanner (System.in);
		int arr []=new int [3];
		arr[0]=8;
		arr[1]=34;
		arr[2]=86;
		int i=0;
		while(flag) {
			try {
				System.out.println("enter index: ");
				int a=sc.nextInt();
				++i;
				if(i<5) {
					System.out.println("element in array is:"+arr[a]);
					flag=false;}
				else {
					flag=false;
					System.out.println("Error");
				}
			}
			catch(Exception e) {
				try {

					throw new myexcept();
				}
				catch(Exception f) {
					System.out.println(f.toString());
					System.out.println();
				}
			}
		}
		sc.close();
	}

}
