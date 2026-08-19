package demo;

import java.util.ArrayList;
import java.util.Arrays;

public class moveNegativePositive {
	public static void main(String args[]) {
        int n = 6;
        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(new Integer[] {-6, 2, -1, -2, 9, 1}));
        ArrayList<Integer> arr2 = new ArrayList<>(Arrays.asList(new Integer[] {0, 1, 1, 1, 0, 1}));
        arrangeposotivenegative(arr, n);
        System.out.println("After sorting:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr.get(i) + " ");
        }
        System.out.println();
        
 

    }

	private static void arrangeposotivenegative(ArrayList<Integer> arr, int n) {
		int low = 0,  high = n - 1; 
		while(low<=high){
			if (arr.get(low)>0){
				int temp=arr.get(low);
				arr.set(low, arr.get(high));
                arr.set(high, temp);
                if(arr.get(low)<0)
                low++;
                high--;
			}
			else{
				low++;
			}
		
		}
	}
	

}
