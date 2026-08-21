package DSA;

public class KadensAlgo {
    public static void main(String[] args) {
        int[] arr = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        //int[] arr = { -2, -1, -3, -1 };
        // Create an instance of Solution class
        KadensAlgo sol = new KadensAlgo();
        int maxSum = sol.maxSubArray(arr);
        // Print the max subarray sum
        System.out.println("The maximum subarray sum is: " + maxSum);
    }
    private int maxSubArray(int[] arr) {
        long maxsum= Long.MIN_VALUE;
        long cursum=0;
        int ansi=-1,ansj=-1,start=0;
        for (int i=0;i<arr.length;i++){
            if (cursum==0){
                start=i;
            }
            cursum+=arr[i];
            if(cursum>maxsum){
                maxsum=cursum;
                ansi=start;
                ansj=i;
            }
            if(cursum<0){
                cursum=0;
            }
    }
return (int)maxsum;
    }
}
