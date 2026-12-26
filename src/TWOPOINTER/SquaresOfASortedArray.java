package TWOPOINTER;

public class SquaresOfASortedArray {
    public static void main(String[] args) {
        int[] nums = {-4, -1, 0, 3, 10};
        int[] result = sortedSquares(nums);
        System.out.print("The squares of the sorted array are: ");
        for (int num : result) {
            System.out.print(num + " ");
        }
    }

    private static int[] sortedSquares(int[] nums) {
        int left = 0, right = nums.length - 1;
        int[] result = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            if (Math.abs(nums[left]) > Math.abs(nums[right])) {
                result[nums.length-1-i] = nums[left] * nums[left];
                left++;
            } else {
                result[nums.length-1-i] = nums[right] * nums[right];
                right--;
            }
        }
        return result;
    }
}
