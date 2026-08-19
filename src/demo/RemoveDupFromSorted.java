package demo;

public class RemoveDupFromSorted {

	// Function to remove duplicate elements
	// This function returns new size of modified array.
	// Using Binary Search to solve the particular problem efficiently
	public static int binarySearch(String[] arr, int low, int high, String arr2) {
		int n = arr.length;
		int res = -1;
		while (low <= high) {
			int mid = low + (high - low) / 2;
			// Check for lower limit
			if (arr[mid].compareTo(arr2)<0 )
				low = mid + 1;
			// Check for higher limit
			else {
				// Move to higher limit
				res = mid;
				high = mid - 1;
			}
		}
		// Check if not found
		if (res == -1)
			return n;

		return res;
	}

	public static int removeDuplicates(String[] arr) {
		int n = arr.length;
		int idx = 0; // It store indexing of unique elements.

		while (idx != n) {
			int i = binarySearch(arr, idx + 1, n - 1, arr[idx]); // It finds upper bound of element.

			if (i == n)
				return idx + 1; // Means that we are not able to find the upper bound of the element.
			idx++;
			arr[idx] = arr[i];
		}
		return idx + 1;
	}

	// Driver code
	public static void main(String[] args) {
		String s="";
		String[] arr = {"a", "b", "b", "c", "d", "d", "d", "e", "e"};

		// removeDuplicates() returns new size of array.
		int n = removeDuplicates(arr);

		// Print updated array
		for (int i = 0; i < n; i++)
			System.out.print(arr[i] + " ");
	}
}

// This code is contributed by akshitaguprzj3

