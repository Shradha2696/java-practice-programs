package SLIDINGWINDOW;

import java.util.HashMap;
import java.util.Map;

public class maxSumDistictSubarray {
    public static void main(String[] args) {
        //int[] arr = {1,5,4,2,9,9,9};
        int[] arr = {1,1,1,7,8,9};
        //int[] arr = {1,1,1,1,1,1};
        int k = 3;
        long maxSum = maximumSubarraySum(arr, k);
        System.out.println("The maximum sum of subarray of length " + k + " is: " + maxSum);
    }
    public static long maximumSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> frequency = new HashMap<>();

        long windowSum = 0;
        long maxSum = 0;
        for (int i = 0; i < nums.length; i++) {
            windowSum += nums[i];
            frequency.put(nums[i], frequency.getOrDefault(nums[i], 0) + 1);
            if (i >= k) {
                int outgoing = nums[i - k];
                windowSum -= outgoing;
                frequency.put(outgoing, frequency.get(outgoing) - 1);
                if (frequency.get(outgoing) == 0) {
                    frequency.remove(outgoing);
                }
            }

            if (i >= k - 1 && frequency.size() == k) {//valid  window
                maxSum = Math.max(maxSum, windowSum);
            }
        }

        return maxSum;
}



        }
