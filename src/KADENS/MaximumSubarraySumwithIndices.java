package KADENS;

public class MaximumSubarraySumwithIndices {
    public static void main(String[] args) {
        int[] nums = {-2,1,-3,4,-1,2,1,-5,4};
        int[] result = maximumSubarraySumWithIndices(nums);
        System.out.println("The maximum subarray sum is: " + result[0]);
        System.out.println("The starting index of the subarray is: " + result[1]);
        System.out.println("The ending index of the subarray is: " + result[2]);
    }

    private static int[] maximumSubarraySumWithIndices(int[] arr) {
        int maxSum=arr[0];
        int currentSum=arr[0];
        int start=0;
        int end=0;
        for (int i = 1; i < arr.length; i++) {
            currentSum+=arr[i];
            if(currentSum>maxSum){
                maxSum=currentSum;
                end=i;
            }
            if(currentSum<0){
                currentSum=0;
                start=i+1;
            }
        }
        return new int[]{maxSum, start, end};
    }

}
