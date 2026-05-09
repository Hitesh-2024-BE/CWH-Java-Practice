package Practice6;

import java.util.Arrays;
import java.util.Scanner;

public class s8 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
	 int []a= {41,43,44,46,47,48,50,123};
	 System.out.println(Arrays.toString(a));
	 int b=0;
	  for (int i=0;i<(a.length-1);i++) {
		 if(a[i]<a[i+1]) {
			 System.out.println(a[i]+"<"+a[i+1]);
		 b+=1;
		 System.out.println(b);
		 }
		 else {
			 break;
		 }
	 } 
	  if(b==7) {
		  System.out.println("Array is sorted");
	  }
	  else {
		  System.out.println("Array is not sorted");
	  } 
	  sc.close();
	}

}
