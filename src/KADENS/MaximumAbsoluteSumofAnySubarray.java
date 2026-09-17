package KADENS;

public class MaximumAbsoluteSumofAnySubarray{
    public static void main(String[] args) {
        int[] nums = {-7,-1,0,-2,1,3,8,-2,-6,-1,-10,-6,-6,8,-4,-9,-4,1,4,-9};
        int maxAbsoluteSum = maxAbsoluteSum(nums);
        System.out.println("The maximum absolute sum of any subarray is: " + maxAbsoluteSum);
    }

    private static int maxAbsoluteSum(int[] nums) {
        int currsum=nums[0];
        int maxsum=nums[0];
        int minend=nums[0];
        int minsum=nums[0];
            for(int i=1;i<nums.length;i++){

            currsum=Math.max(nums[i],(currsum+nums[i]));//we are checking if the current number is greater than the sum of the current number and the previous sum,
            // if it is then we will take the current number as the new sum

            maxsum=Math.max(currsum,maxsum);// we are checking if the current sum is greater than the maximum sum,
            // if it is then we will take the current sum as the new maximum sum

            minend=Math.min(nums[i],(minend+nums[i])); // we are checking if the current number is less
            // than the sum of the current number and the previous minimum sum,
            minsum=Math.min(minend,minsum);// if it is then we will take
            // the current number as the new minimum sum

        }

        return Math.max(maxsum,(Math.abs(minsum)));

    }
    }

