package Sorting;

public class SelectionSort {
    public static void selectionSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }
            // Swap the found minimum element with the first element
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
    }

    public void findKthSmallestElement(int arr[], int n, int k) {
for(int i=0;i<k+1;i++) {
    int min = i;
    for (int j = i + 1; j < n; j++) {
        if (arr[j] < arr[min]) {
            min = j;
        }
    }
    int temp = arr[min];
    arr[min] = arr[i];
    arr[i] = temp;
}
        System.out.println("Kth smallest element is: " + arr[k - 1]);
    }

    public static void main(String[] args) {
        int[] arr = {64, 25, 12, 22, 11,91, 90, 100, 200, 20, 400};
        SelectionSort sorter = new SelectionSort();
        sorter.findKthSmallestElement(arr, arr.length, 5);
       // SelectionSort.selectionSort(arr);
//        System.out.println("Sorted array");
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }

    }
}

