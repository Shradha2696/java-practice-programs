package PREFIXSUM;

import java.util.HashMap;
import java.util.Map;

public class SubarrayDivisbleByK {
    public int subarraysDivByK(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1); // Initialize the map with a prefix sum of 0 at index 1
        int prefixSum=0;
        int count=0;
        for (int i=0;i<nums.length;i++){
            prefixSum+=nums[i];
            int mod = prefixSum % k;
            // Handle negative prefix sums
            if(mod<0){
                mod += k;
            }
            if(map.containsKey(mod)){
                count += map.get(mod);
            }
            map.put(mod, map.getOrDefault(mod, 0) + 1);
        }
        return count;
    }
    public static void main(String[] args) {
        SubarrayDivisbleByK sol = new SubarrayDivisbleByK();
        int[] arr = {4, 5, 0, -2, -3, 1};
        int k = 5;
        int count = sol.subarraysDivByK(arr, k);
        System.out.println("The number of subarrays with sum divisible by " + k + " is: " + count);
    }
}
