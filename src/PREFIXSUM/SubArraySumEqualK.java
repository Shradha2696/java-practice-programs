package PREFIXSUM;

import java.util.HashMap;

public class SubArraySumEqualK {
    public int subarraySum(int[] nums, int k) {
        int count = 0, prefixSum = 0;
        HashMap<Integer, Integer> prefixSumCount = new HashMap<>();
        prefixSumCount.put(0,1);
        for(int right=0;right<nums.length;right++){
            prefixSum+=nums[right];
            if(prefixSumCount.containsKey(prefixSum-k)) {
                count += prefixSumCount.get(prefixSum - k);
            }
                prefixSumCount.put(prefixSum, prefixSumCount.getOrDefault(prefixSum, 0) + 1);
        }


return count;
    }
    public static void main(String[] args) {
        SubArraySumEqualK sol = new SubArraySumEqualK();
        int[] arr = {1, 2, 3};
        int k = 3;
        int count = sol.subarraySum(arr, k);
        System.out.println("The number of subarrays with sum equal to " + k + " is: " + count);
    }
}
