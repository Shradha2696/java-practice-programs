package SLIDINGWINDOW;

public class MaxDiffBtwIncreasingEle {
    public static void main(String[] args) {
        int[] arr = {7, 9, 5, 6, 3, 2};
        int n = arr.length;
        int maxDiff = findMaxDiff(arr, n);
        System.out.println("Maximum difference between increasing elements: " + maxDiff);
    }

    private static int findMaxDiff(int[] arr, int n) {

        if (n < 2) {
            return 0; // Not enough elements to find a difference
        }


       return 0;

    }
}
