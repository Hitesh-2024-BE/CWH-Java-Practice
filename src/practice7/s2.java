package practice7;

import java.util.Scanner;

public class s2 {
    static int pattern(int a) {
    	int i=1;
    	while(i<=a) {
    		int j=1;
    		while(j<=i){
    			System.out.print("*");
    			j++;
    		}
    		System.out.println();
    		i++;
    	}
    	return 0;
    }
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Lines of pattern:");
		int a=sc.nextInt();
	 pattern(a);

	}
	/*private static void newInt() {
		// TODO Auto-generated method stub
		
	}*/

}
