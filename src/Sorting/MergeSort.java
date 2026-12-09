package Sorting;

public class MergeSort {
    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6, 7};
        int n = arr.length;
        int [] sortedArr=mergeSort(arr, 0, n - 1);
        System.out.println("Sorted array");
        for (int i = 0; i < n; i++) {
            System.out.print(sortedArr[i] + " ");
        }
    }

    private static int[] mergeSort(int[] arr, int low, int high) {
        if (low == high) {
            int base[] = new int[1];
            base[0] = arr[low];
            return base;
        } else {
            int mid = (low + high) / 2;
            int[] arr1 = mergeSort(arr, low, mid);
            int[] arr2 = mergeSort(arr, mid + 1, high);
            return mergeTwoSortedArrays(arr1, arr2);
        }
    }

    private static int[] mergeTwoSortedArrays(int[] arr1, int[] arr2) {
        int[] merged = new int[arr1.length + arr2.length];
        int i = 0, j = 0, k = 0;
        while (i <= arr1.length - 1 && j <= arr2.length - 1) {
            if (arr1[i] < arr2[j]) {
                merged[k] = arr1[i];
                i++;
            } else {
                merged[k] = arr2[j];
                j++;
            }
            k++;
        }
        while (i < arr1.length) {
            merged[k] = arr1[i];
            i++;
            k++;
        }
        while (j < arr2.length) {
            merged[k] = arr2[j];
            j++;
            k++;
        }
        return merged;
    }//complexity of mergeTwoSortedArrays is O(n+m) where n and m are the lengths of the two arrays.

}
