package SLIDINGWINDOW;

import java.util.HashMap;
import java.util.Map;

public class MinimumSumArrayLength {

    public static void getSubarray(int []a, int k) {
        int n = a.length;
        Map<Integer, Integer> preSumMap = new HashMap<>();
        int sum = 0, end = -1, start = 0;
        for (int i = 0; i < n; i++) {
            sum += a[i];
            int cursum = sum - k;
            if (sum - k == 0) {
                start = 0;
                end = i;
                break;
            }
            if (preSumMap.containsKey(cursum)) {
                start = preSumMap.get(cursum) + 1;
                end = i;
                break;
            }
            preSumMap.put(sum, i);

        }
        if (end == -1) {
            System.out.println("Not found");
        }
    }

 public static void getLargestSubarray(int[] a, int k) {
     int n = a.length, end = -1, start = 0;
     Map<Integer, Integer> preSumMap = new HashMap<>();
     int sum = 0,count=0;
     long maxLength = 0,  len = 0;
     for (int i = 0; i < n; i++) {
         sum +=a[i];
         if(sum==k){
             len=i+1;
             if (len>maxLength){
                 maxLength=len;
             }

         }
         int remsum = sum - k;
         if (preSumMap.containsKey(remsum)) {
             start = preSumMap.get(remsum) + 1;
             end = i;
             len = end - start + 1;
             count++;
             if (len>maxLength){
                 maxLength=len;

             }
         }
         if(! preSumMap.containsKey(sum) )
             preSumMap.put(sum, i);
         }

     System.out.println("max length : "+maxLength);
     System.out.println("occurences found : "+count);

 }

        public static void main(String[] args) {
            // int[] a = { 0, -1, 1,2,-1,2,1};
            int []a={10,15,-5,-15,20,-10,25};
            int k = 5;
         getLargestSubarray(a, k);
            int[] arr = {3, 1, 2, 4};
            int count = 6;
            //  int cnt = findAllSubarraysWithGivenSum(arr, count);
        }
    }




