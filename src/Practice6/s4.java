package Practice6;

import java.util.Arrays;

public class s4 {

	public static void main(String[] args) {
		int [][]a= {{12,2,3},{16,45,67}};
		int [][]b= {{34,56,23},{3,5,26}};
		/*for (int [] e:a) {
			for(int c:e) {
				for(int []d:b) {
					for(int f:d) {
						System.out.println(c+f);	
					}
				}
				
			}
		}*/
		 int [][]c=new int[2][3];
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<3;j++) {
			    c[i][j] = a[i][j]+b[i][j];
				System.out.println(a[i][j]+b[i][j]);
			}
		}
			for(int[]t:c) {
				System.out.println(Arrays.toString(t));
		} 
	}

}
