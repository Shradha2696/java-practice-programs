package SLIDINGWINDOW;

public class MinSubarrayLenWithTarget {
    /*Input: target = 7, nums = [2,3,1,2,4,3]
Output: 2
Explanation: The subarray [4,3] has the minimal length under the problem constraint.*/
    public static int minSubArrayLen(int target, int[] nums) {

        int minLength = Integer.MAX_VALUE;
        int left = 0;
        int sum = 0;

        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];

            while (sum >= target) {
                minLength = Math.min(minLength, right - left + 1);
                sum -= nums[left];
                left++;
            }
        }

        return minLength == Integer.MAX_VALUE ? 0 : minLength;
    }

    public static void main(String[] args) {
        //int[] arr = {1,5,4,2,9,9,9};
        int[] arr = {2, 3, 1, 2, 4, 3};
        int k = 7;
        int minlength = minSubArrayLen(k, arr);
        System.out.println("The minimum length of subarray of target " + k + " is: " + minlength);

    }
}

