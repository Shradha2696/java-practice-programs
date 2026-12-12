package Sorting;

public class QuickSort {
    public static void main(String[] args) {
        int[] arr = {10, 7, 80, 11, 1, 56};
        int n = arr.length;
        quickSort(arr, 0, n - 1);
        //sortAccordingToPivot(arr, 23);
        System.out.println("Sorted array");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    private static int [] quickSort(int[] arr, int low, int high) {
        if(low>=high){
            return arr;
        }
        int pivotIndex = partition(arr, low, high);

        quickSort(arr, low, pivotIndex - 1);
        quickSort(arr, pivotIndex + 1, high);
        return arr;

    }
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int right = high - 1;
        while (low <= right) {
            if (arr[low] < pivot) {
                low++;
            } else {
                int temp = arr[low];
                arr[low] = arr[right];
                arr[right] = temp;
                right--;
            }
        }
        //swap low and high so that pivot has smaller elements to the left and greater elements to the right
        arr[high] = arr[low];
        arr[low] = pivot;
        return low;
    }
    private static void sortAccordingToPivot(int[] arr,int pivotelement) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            if (pivotelement > arr[left]) {
                left++;
            } else {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                right--;
            }
        }
        System.out.println("Sorted array");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
