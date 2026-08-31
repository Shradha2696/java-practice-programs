package PREFIXSUM;

import java.util.HashMap;
import java.util.Map;

public class ContinousSubarrayMultipleofK {
    public boolean checkSubarraySum(int[] nums, int k) {
Map<Integer, Integer> map = new HashMap<>();
map.put(0, -1); // Initialize the map with a prefix sum of 0 at index -1
        int prefixSum=0;
        for (int i=0;i<nums.length;i++){
          prefixSum+=nums[i];
          if(map.containsKey(prefixSum%k)){
                if(i-map.get(prefixSum%k)>=2){
                    return true;
                }
          }else{
                map.put(prefixSum%k,i);}

        }

        return false;
    }
    public static void  main(String[] args) {
        ContinousSubarrayMultipleofK sol = new ContinousSubarrayMultipleofK();
        int[] arr = {5, 0, 0, 0};//0 % 3 = 0 ✅
        int k = 3;
        boolean result = sol.checkSubarraySum(arr, k);
        System.out.println("The array has a continuous subarray whose sum is a multiple of " + k + ": " + result);
    }
}
