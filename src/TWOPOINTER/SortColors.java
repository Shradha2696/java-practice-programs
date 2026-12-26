package TWOPOINTER;

public class SortColors {
    public void sortColors(int[] nums) {
        int low = 0, mid=0, high = nums.length - 1;
        while (mid <= high) {
            if (nums[mid] == 0) {
                int temp=nums[low];
                nums[low]=nums[mid];
                nums[mid]=temp;
                low++;
                mid++;
            }
            //here we swap high mid
            else if(nums[mid]==2){
                int temp=nums[high];
                nums[high]=nums[mid];
                nums[mid]=temp;
                high--;
            }
            else{
                mid++;
            }
            }
    }
    public static void main(String[] args) {
        SortColors obj = new SortColors();
        int[] nums = {2, 0, 2, 1, 1, 0};
        obj.sortColors(nums);
        System.out.print("Array after sorting colors: ");
        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
}
