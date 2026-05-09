package Practice14;

import java.util.Scanner;

public class s5 {
	static void og() throws ArrayIndexOutOfBoundsException {
		boolean flag=true;
		int i=0;
		int arr []=new int [3];
		arr[0]=8;
		arr[1]=34;
		arr[2]=86;

		Scanner sc=new Scanner (System.in);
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
				System.out.print("some error occured: ");
				System.out.println(e);
				System.out.println();
			}
		}
		sc.close();
	}
	public static void main(String[] args) {

		try {
			og();
		}
		catch(Exception e) {
			System.out.print("some error occured: ");
			System.out.println(e);
			System.out.println();
		}
	}
}


