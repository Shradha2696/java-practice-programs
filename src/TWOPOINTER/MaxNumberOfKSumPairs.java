package TWOPOINTER;

import java.util.Arrays;

public class MaxNumberOfKSumPairs {
    public static void main(String[] args) {
        int[] nums = {4,4,1,3,1,3,2,2,5,5,1,5,2,1,2,3,5,4};
        int k = 2;
        int maxPairs = MaxNumberOfKSumPairs.maxOperations(nums, k);
        System.out.println("The maximum number of pairs with sum equal to " + k + " is: " + maxPairs);
    }
    public static  int maxOperations(int[] nums, int k) {
        Arrays.sort(nums);
        int left = 0, right = nums.length - 1, count = 0;
        while (left < right) {
            if (nums[left] + nums[right] == k) {
                count++;
                left++;
                right--;
            } else if (nums[left] + nums[right] < k) {
                left++;
            } else {
                right--;
            }
        }
        return count;
    }
}
//complexity of this solution is O(nlogn) because we are sorting .
// for sorting we are using Arrays.sort() which uses dual-pivot quicksort algorithm
// which has average time complexity of O(nlogn)
// and worst case time complexity of O(n^2) but it is rare to occur.

// then using two pointers to find the pairs. which has time complexity of O(n) as we are traversing the array once.
// The space complexity is O(1) as we are using constant extra space.

//nlogn+n=nlogn
