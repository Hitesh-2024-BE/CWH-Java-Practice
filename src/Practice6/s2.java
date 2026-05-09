package Practice6;
import java.util.Arrays;
import java.util.Scanner;

public class s2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		int[] arr ={3, 8, 12, 17, 21, 35, 1, 59};
        Arrays.sort(arr);
        System.out.println("Array: " + Arrays.toString(arr));
        System.out.print("Enter the number to search: ");
        int target = sc.nextInt();

        // Perform binary search (array must be sorted)
        int index = Arrays.binarySearch(arr, target);

        if (index >= 0) {
            System.out.println(target + " found at index " + index);
        } else {
            System.out.println(target + " not found in the array.");
        }

        sc.close();
        
	
		/* float []a= {2.654f,23.765f,76.65f,1,0,3.65f,76.54f,23.65f};
		 System.out.println("enter number: ");
		 float b=sc.nextFloat();
		 boolean c = false;
		 for(float e:a) {
			 if(b==e) {
				 c=true;
				 break;
			 }
			 
		 }
		 if(c){
			 System.out.println("Present");
		 }
		 else {
			 System.out.println("Not present");
		 }
		 sc.close(); */
	}

}
