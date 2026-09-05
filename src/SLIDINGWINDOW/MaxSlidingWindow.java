package SLIDINGWINDOW;

import java.util.ArrayDeque;
import java.util.Deque;

public class MaxSlidingWindow {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] result = new int[n - k + 1];

        Deque<Integer> deque = new ArrayDeque<>();

            for (int right = 0; right < n; right++) {

                // 1. Remove element which has left the window
                if (!deque.isEmpty() &&
                        deque.peekFirst() < right - k + 1) {

                    deque.pollFirst();
                }

                // 2. Remove smaller elements
                while (!deque.isEmpty() &&
                        nums[deque.peekLast()] <= nums[right]) {

                    deque.pollLast();
                }

                // 3. Add current index
                deque.offerLast(right);
            // 4. Store maximum
            if (right >= k - 1) {
                result[right - k + 1] =
                        nums[deque.peekFirst()];
            }
            }

        return result;
/*        int left = 0;
        int max = -1;
        int N= nums.length;
        int[] maxLengthArray = new int[N-k+1];

        for (int right = 0; right < N; right++) {

            if (right - left + 1 == k) {
                max = Math.max(max, nums[right]);
                maxLengthArray[right - k + 1] = max;
            }
            max = Math.max(max, nums[right]);
            while (right - left + 1 > k) {
                left++;
                max = Math.max(max, nums[left]);
                maxLengthArray[right - k + 1] = max;
            }

        }
    return maxLengthArray;*/
    }
    public static void main(String[] args) {
        MaxSlidingWindow obj = new MaxSlidingWindow();
        int[] nums = {1,3,-1,-3,5,3,6,7}; int k=3;
        //int[] nums = {1,-1};int k = 1;
        int[] result = obj.maxSlidingWindow(nums, k);
        System.out.print("The maximum values in each sliding window are: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }
}
