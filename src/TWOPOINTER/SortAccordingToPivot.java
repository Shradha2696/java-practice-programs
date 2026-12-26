package TWOPOINTER;

public class SortAccordingToPivot {
    public static void main(String[] args) {
        int[] arr = {9, 12, 5, 10, 14, 3, 10};
        int n = arr.length;
        //sortAccordingToPivot(arr,23 );
        pivotArray(arr, 10);
        System.out.println("Sorted array");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }

    private static void sortAccordingToPivot(int[] arr, int pivotelement) {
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

    public static int[] pivotArray(int[] nums, int pivot) {
        int low = 0, mid = 0, high = nums.length - 1;
        while (mid <= high) {
            if (pivot > nums[mid]) {
                int temp = nums[low];
                nums[low] = nums[mid];
                nums[mid] = temp;
                low++;
                mid++;
            }
            //here we swap high mid
            else if (pivot < nums[mid]) {
                int temp = nums[high];
                nums[high] = nums[mid];
                nums[mid] = temp;
                high--;
            } else {
                mid++;
            }
        }
        return nums;
    }
}

