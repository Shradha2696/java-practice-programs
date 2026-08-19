package demo;

public class RemoveDuplicateIntegerFromArray {
	public static void main(String[] args) {
	       int arr[] = {1,1,2,2,2,3,3};
	       int arr2[] = {1,1,2,2,2,3,3};
	        int k = removeDuplicates(arr);
	        System.out.println("The array after removing duplicate elements is ");
	        for (int i = 0; i < k; i++) {
	            System.out.print(arr[i] + " ");
	        }
	        System.out.println(checkIfSorted(arr2));
	        System.out.println();
	        String[] arr3 = {"a", "b", "b", "c", "d", "d", "d", "e", "e"};
	        int s = removeStringDuplicates(arr3);
	        System.out.println("The array after removing duplicate elements is ");
	        for (int i = 0; i < s; i++) {
	            System.out.print(arr3[i] + " ");
	        }
	    }

	private static boolean checkIfSorted(int[] arr) {
		for (int i=1;i<arr.length;i++){
			if (arr[i]<arr[i-1]){
				return false;
			}
		}
		return true;
	}

	private static int removeDuplicates(int[] arr) {
		int i=0;
		 for (int j = 1; j < arr.length; j++) {
		if(arr[i]!=arr[j]){
			i++;
			arr[i]=arr[j];
		}	
			
		}
		return i+1;
	}
	
	private static int removeStringDuplicates(String[] arr) {
		int i=0;
		 for (int j = 1; j < arr.length; j++) {
		if(!arr[i].equals(arr[j])){
			i++;
			arr[i]=arr[j];
		}	
			
		}
		return i+1;
	}

}
