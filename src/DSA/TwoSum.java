package DSA;

import java.util.HashMap;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        HashMap <Integer,Integer>hmap=new HashMap<>();
for (int i=0;i<nums.length;i++){
    int more=target-nums[i];
    if(hmap.containsKey(target)){
        return new int[] { hmap.get(more), i };
    }
    hmap.put(nums[i],i);
}
return new int[]{-1,-1};
    }
    public class Main {
        public static void main(String[] args) {
            TwoSum sol = new TwoSum();
            int[] arr = {2, 6, 5, 8, 11};
            int target = 14;

            System.out.println(sol.twoSum(arr, target));
            int[] res = sol.twoSum(arr, target);
            System.out.println("[" + res[0] + ", " + res[1] + "]");
        }
    }
}

