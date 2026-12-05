package Searching;

public class MinInRotedSortedArray {
    public static void main(String[] args) {
        int[] nums = {4, 5, 6, 7, 1, 0,2};
        int min = findMin(nums);
        System.out.println("The minimum element in the rotated sorted array is: " + min);
    }

    private static int findMin(int[] nums) {
        int start = 0;
        int end = nums.length - 1;
// how will we know the number of rotations? we can find the minimum element in the rotated sorted array using binary search.
// The minimum element is the only element whose previous element is greater than it. If we find such an element, we return it.
// If we do not find such an element, then the array is not rotated.
        while (start < end) {// While there are at least two elements in the search space start is not equal to end because
            int mid = start + (end - start) / 2;

            if (nums[mid] > nums[end]) {
                // The minimum is in the right half
                start = mid + 1;
            } else {
                // The minimum is in the left half (including mid)
                end = mid;
            }
        }

        return nums[start];
    }

}
