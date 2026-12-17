package PREFIXSUM;

import java.util.HashMap;
import java.util.Map;

//1365 922 2016 414 2164 2578 315
public class NumberSmallerThanTheCurrent {
    public static void main(String[] args) {
        int[] arr = {8, 1, 2, 2, 3};
        int n = arr.length;
        int[] result = smallerNumbersThanCurrent(arr);
        System.out.println("Result array");
        for (int i = 0; i < n; i++) {
            System.out.print(result[i] + " ");
        }
    }


        private static int[] smallerNumbersThanCurrent(int[] arr) {
            int n = arr.length;
            int[] result = new int[n];
            Map<Integer, Integer> map = new HashMap<>();

            // Step 1: Calculate frequency
            for (int i = 0; i < n; i++) {
                map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
            }

            // Step 2: Calculate prefix sum
            int prefixSum = 0;

            for (int i = 0; i <= 100; i++) {
                int frequency = map.getOrDefault(i, 0);
                map.put(i, prefixSum);
                prefixSum += frequency;
            }

            // Step 3: Populate result
            for (int i = 0; i < n; i++) {
                result[i] = map.get(arr[i]);
            }

            return result;
        }
}
