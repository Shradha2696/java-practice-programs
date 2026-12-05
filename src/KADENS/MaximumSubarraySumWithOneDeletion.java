package KADENS;

public class MaximumSubarraySumWithOneDeletion {
    public static void main(String[] args) {
        int[] nums = {2,1,-2,-5,-2};
        int maxSum = maximumSum(nums);
        System.out.println("The maximum subarray sum with one deletion is: " + maxSum);
    }

    private static int maximumSum(int[] arr) {

        int noDelete = arr[0];
        int oneDelete =arr[0];
        int answer = arr[0];

        for (int i = 1; i < arr.length; i++) {
            int previousOneDelete = oneDelete;
            int previousNoDelete = noDelete;
            noDelete = Math.max(
                    arr[i],
                    previousNoDelete + arr[i]
            );
            oneDelete = Math.max(
                    previousNoDelete,              // delete arr[i]
                    previousOneDelete + arr[i]     // deleted something earlier
            );
            answer = Math.max(answer, Math.max(noDelete, oneDelete));
        }

        return answer;
    }
}
