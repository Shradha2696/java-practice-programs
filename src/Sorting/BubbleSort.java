package Sorting;

public class BubbleSort {
    public void bubbleSort(int arr[], int n) {
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < n - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
    public int findKthLargest(int arr[], int n,int k) {
        for (int i = 1; i < k+1; i++) {
            for (int j = 0; j < n - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr[n-k];
    }

    public static void main(String args[]) {
        int arr[] = {64, 25, 12, 22, 11, 90, 100, 200, 20, 400};
        int n = arr.length;
        BubbleSort ob = new BubbleSort();
        //ob.bubbleSort(arr, n);

//        System.out.println("Sorted array");
//        for (int i = 0; i < n; i++) {
//            System.out.print(arr[i] + " ");
//        }
        System.out.print( ob.findKthLargest(arr,n,5));
    }
}
//complexity of bubble sort is O(n^2) and space complexity is O(1).
//if they ask k largest element in the array then we can sort the array and return the k-1 index element.

