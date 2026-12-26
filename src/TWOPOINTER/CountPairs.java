package TWOPOINTER;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CountPairs {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<Integer>();
        list.add(-1);
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(1);
        int target = 2;
        int count = CountPairs.countPairs(list, target);
        System.out.println("The number of pairs with sum equal to " + target + " is: " + count);
    }

    public static int countPairs(List<Integer> nums, int target) {
       // Arrays.sort(nums);
        int left = 0, right = nums.size() - 1, count = 0;
        while (left <= right) {
            if (nums.get(left) + nums.get(right) < target) {
                left++;
                count++;
            } else {
                right--;
            }
        }
        return count;
    }
}
