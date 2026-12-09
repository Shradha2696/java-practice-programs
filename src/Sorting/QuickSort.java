package Sorting;

public class QuickSort {
    public static void main(String[] args) {
        int[] arr = {10, 7, 80, 11, 1, 56};
        int n = arr.length;
        //quickSort(arr, 0, n - 1);
        sortAccordingToPivot(arr, 23);
        System.out.println("Sorted array");
/*        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }*/
    }

    private static void quickSort(int[] arr, int i, int i1) {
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
