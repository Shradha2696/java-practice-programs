package DSA;

import java.util.HashSet;

public class DuplicateInArray {
    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 1};

        DuplicateInArray sol = new DuplicateInArray();

        boolean res = sol.containsDuplicate(nums);

        System.out.println(res ? "true" : "false");
    }

    private boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        return set.size() < nums.length;
    }
}
