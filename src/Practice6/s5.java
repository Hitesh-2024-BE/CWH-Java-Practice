package Practice6;

import java.util.Arrays;

public class s5 {

	public static void main(String[] args) {
		int []a= {23,34,78,37,67};
		int k=0;
		int[]b= new int[5];
		for(int i=4;i>=0;i--) {
					if(k<=b.length) {
						b[k]=a[i];
						System.out.println(b[k]);
						k++;
			}
		}
			System.out.println(Arrays.toString(b));
	}

}
