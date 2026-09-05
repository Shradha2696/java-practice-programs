package SLIDINGWINDOW;

public class MaxConsecutiveonesIII {
    public int longestOnes(int[] nums, int k) {
        int left = 0;
        int maxFrequency = 0;
        int maxLength = 0;
for(int right = 0; right < nums.length; right++) {
            if (nums[right] == 1) {
                maxFrequency++;
            }

           while((right - left + 1) - maxFrequency > k) {
                if (nums[left] == 1) {
                    maxFrequency--;
                }
                left++;
            }

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
    public static void main(String[] args) {
        MaxConsecutiveonesIII obj = new MaxConsecutiveonesIII();
        int[] nums = {1,1,0,0,1,1,1,0,1,1};
        int k = 2;
        int length = obj.longestOnes(nums, k);
        System.out.println("The length of the longest subarray with at most " + k + " zeros is: " + length);
    }
}
