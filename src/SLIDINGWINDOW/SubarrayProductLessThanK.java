package SLIDINGWINDOW;

public class SubarrayProductLessThanK {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int left = 0;
        int product = 1;
        int count = 0;

        for (int right = 0; right < nums.length; right++) {
            product*=nums[right];
            while(product>=k && left<=right){
                product/=nums[left];
                left++;
            }
            count+=right-left+1;
        }
        return count;
    }
    public static void main(String[] args) {
        SubarrayProductLessThanK obj = new SubarrayProductLessThanK();
        int[] nums = {10, 5, 2, 6};
        int k = 100;
        int count = obj.numSubarrayProductLessThanK(nums, k);
        System.out.println("The number of contiguous subarrays with product less than " + k + " is: " + count);
    }
}
