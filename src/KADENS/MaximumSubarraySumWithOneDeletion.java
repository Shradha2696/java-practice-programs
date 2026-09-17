package KADENS;

public class MaximumSubarraySumWithOneDeletion {
    public static void main(String[] args) {
        int[] nums = {1,-2,-2,3};
        int maxSum = maximumSum(nums);
        System.out.println("The maximum subarray sum with one deletion is: " + maxSum);
    }

    private static int maximumSum(int[] arr) {

        int noDelete = arr[0];
        int oneDelete = Integer.MIN_VALUE;
        int answer = arr[0];



            for (int i = 1; i < arr.length; i++) {
                int previousNoDelete = noDelete;
                int previousOneDelete = oneDelete;
                // Update oneDelete to be the maximum of previous noDelete or previous oneDelete plus current element
                oneDelete=Math.max(previousNoDelete, previousOneDelete + arr[i]);
                // Update noDelete to be the maximum of current element or previous noDelete plus current element
                noDelete = Math.max(arr[i], previousNoDelete + arr[i]);
                answer = Math.max(answer, Math.max(noDelete, oneDelete));
        }
        return answer;
    }
}
