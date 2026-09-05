package SLIDINGWINDOW;

public class MaxConsecutiveones {
    public int findMaxConsecutiveOnes(int[] nums) {
        int left = 0,maxLength=0;
        for(int right=0;right<nums.length;right++){
            if(nums[right]==0){
                left=right+ 1;
            }
            maxLength = Math.max(maxLength, right - left + 1);
        }


        return maxLength;
    }
    public static void main(String[] args) {
        MaxConsecutiveones obj = new MaxConsecutiveones();
        int[] nums = {1,1,0,1,1,1,0,1,1,1,1,1};
        int length = obj.findMaxConsecutiveOnes(nums);
        System.out.println("The length of the longest consecutive ones is: " + length);
    }
}
