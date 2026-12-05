package KADENS;

public class MaxSubArraySum {
    public static void main(String[] args) {
        int[] nums = {-2,1,-3,4,-1,2,1,-5,4};
        int maxSum = maxSubArray(nums);
        System.out.println("The maximum subarray sum is: " + maxSum);
    }

    private static int maxSubArray(int[] nums) {
        int cursum=0,maxSum=nums[0];
        for(int num : nums) {
            cursum+=num;
            maxSum=Math.max(cursum, maxSum);
            if(cursum<0) cursum=0; // reset cursum if it becomes negative
        }
        return maxSum;
    }
}
