package SLIDINGWINDOW;

import java.util.HashMap;
import java.util.Map;

public class SubarrayWithKDistinctIntegers {
    public int atMost(int[] nums, int k) {
        int left = 0;
        int count = 0;
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int right = 0; right < nums.length; right++) {
            frequency.put(nums[right], frequency.getOrDefault(nums[right], 0) + 1);
            while (frequency.size() > k) {
                frequency.put(nums[left], frequency.get(nums[left]) - 1);
                if (frequency.get(nums[left]) == 0) {
                    frequency.remove(nums[left]);
                }
                left++;
            }

            count += right - left + 1;
        }
            return count;
    }
    public int subarraysWithKDistinct(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1); //because the number of subarrays with exactly k
        // distinct integers is equal to the number of subarrays with
        // at most k distinct integers
        // minus the number of subarrays
        // with at most (k - 1) distinct integers.
    }
    public static void main(String[] args) {
        SubarrayWithKDistinctIntegers obj = new SubarrayWithKDistinctIntegers();
        int[] nums = {1,2,1,2,3};
        int k = 2;
        int count = obj.subarraysWithKDistinct(nums, k);
        System.out.println("The number of subarrays with exactly " + k + " distinct integers is: " + count);
    }
}
