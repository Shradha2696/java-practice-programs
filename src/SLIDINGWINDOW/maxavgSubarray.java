package SLIDINGWINDOW;

public class maxavgSubarray {

    public static void main(String[] args) {
        int[] arr = {5};
        int k = 1;
        double maxAvg = findMaxAverage(arr, k);
        System.out.println("The maximum average of subarray of length " + k + " is: " + maxAvg);
    }

    /*private static double findMaxAverage(int[] arr, int k) {
        int n = arr.length;
        if (n < k) {
            throw new IllegalArgumentException("Array length must be greater than or equal to k");
        }

        // Calculate the sum of the first 'k' elements
        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        // Initialize maxSum with the sum of the first 'k' elements
        int maxSum = sum;

        // Slide the window over the array
        for (int i = k; i < n; i++) {
            sum += arr[i] - arr[i - k]; // Update the sum by adding the next element and removing the first element of the previous window
            maxSum = Math.max(maxSum, sum); // Update maxSum if the current sum is greater
        }

        // Return the maximum average
        return (double) maxSum / k;
    }*/
    private static double findMaxAverage(int[] nums, int k) {
    double maxavg=0.0;
    double avg=0.0;
    int sum=0;

       for (int i=0;i<k ;i++){
        sum=sum+nums[i];}


    avg=sum*1.0/k;
        maxavg=avg;

       for (int i=k;i<nums.length;i++){
        sum=sum+nums[i]-nums[i-k];
        avg=sum*1.0/k;
        maxavg=Math.max(maxavg,avg);
    }
       return maxavg;
}

}
