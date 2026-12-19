package TWOPOINTER;

import java.util.HashMap;
import java.util.Map;

public  class TWOSUMwithmap {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> indexMap = new HashMap<Integer, Integer>();
        int[] answer = new int[2];
        for (int i = 0; i < nums.length; i++) {
            if (indexMap.containsKey(target - nums[i])) {
                answer[0] = indexMap.get(target - nums[i]);
                answer[1] = i;
                return answer;
            } else {
                indexMap.put(nums[i], i);
            }
        }
        return answer;
    }

public static void main(String[] args) {
    TWOSUMwithmap obj = new TWOSUMwithmap();
    int[] numbers = {2, 7, 11, 15};
    int target = 14;
    int[] result = obj.twoSum(numbers, target);
    System.out.println("Indices of the two numbers that add up to the target: [" + result[0] + ", " + result[1] + "]");
}
}
