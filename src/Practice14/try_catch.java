package Practice14;

import java.util.Scanner;

public class try_catch {

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		int arr []=new int [3];
		arr[0]=8;
		arr[1]=34;
		arr[2]=86;

		System.out.println("enter index: ");
		int a=sc.nextInt();
		System.out.println("divide number by: ");
		int b=sc.nextInt();

		try {
			System.out.println("element in array is:"+arr[a]);
			System.out.println("productnafter dividing is: "+arr[a]/b);
		}
		catch(ArithmeticException e) {
			System.out.print(e );

		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.toString() );    // programmer friendly
			System.out.println();
			System.out.println(e);
			System.out.println();
			System.out.println(e.getMessage());  //user friendly
			System.out.println();
			System.out.println(e.getStackTrace());
			System.out.println();
			e.printStackTrace();
		}
		catch(Exception e) {
			System.out.print("some error occured: ");
			System.out.println(e);
		}

	}
}
