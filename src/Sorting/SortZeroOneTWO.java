package Sorting;

class SortZeroOneTWO {
    public static void main(String[] args) {
        int[] arr = {0, 1, 2, 0, 1, 2};
        int[] arr2 = {0, 1, 9, 0, 11, 2};
        int n = arr.length;
        sortZeroesOnesTwos(arr, n);
        shiftAllZeros(arr2,n);
        for (int i : arr2) {
            System.out.print(i + " ");
        }
    }

    private static void sortZeroesOnesTwos(int[] arr, int n) {
        int low = 0, mid = 0, high = n - 1;
        while (mid <= high) {
            if (arr[mid] == 0) {
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;
                low++;
                mid++;
            } else if (arr[mid] == 1) {
                mid++;
            } else {
                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;
                high--;

            }
        }
    }

    private static void shiftAllZeros(int[] arr, int n) {
        int low = 0,mid=0, high = n - 1;
        while (mid <= high) {
            if (arr[mid] == 0) {
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;
                mid++;
                low++;
            } else if (arr[mid] == 1) {
                mid++;
            } else {
                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;
                high--;
            }
        }
    }
}

