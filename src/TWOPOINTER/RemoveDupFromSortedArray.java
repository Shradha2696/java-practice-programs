package TWOPOINTER;

public class RemoveDupFromSortedArray {
    public static int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        int left = 0;
        for (int right = 1; right < nums.length; right++) {
            if (nums[right] != nums[left]) {
                left++;
                nums[left] = nums[right];
            }
        }
        return left + 1;
    }
    public static int removeDuplicatesForAtmostTwice(int[] nums) {
        if (nums.length == 0) return 0;
        int left = 0;
        int count = 1;
        for(int right=1;right<nums.length;right++){
            if(nums[right]==nums[left]){
                count++;
            } else {
                count=1;
            }
            if(count<=2){
                left++;
                nums[left]=nums[right];
            }
        }
        return left + 1;
    }
    public static void main(String[] args) {
        int[] nums = {0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        int newLength = removeDuplicatesForAtmostTwice(nums);
        System.out.println("New length after removing duplicates: " + newLength);
        System.out.print("Array after removing duplicates: ");
        for (int i = 0; i < newLength; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
