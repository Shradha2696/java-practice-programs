package Searching;

public class FindFirstLastOccurance {
    public int[] searchRange(int[] nums, int target) {
        int[] result = {-1, -1};

        int start=0;
        int end=nums.length-1;
        // Find first occurrence
        while(start<=end){
            int mid=start+(end-start)/2;
            if(nums[mid]==target){
                result[0]=mid;
                end=mid-1; // Continue searching in the left half
            }else if(nums[mid]<target){
                start=mid+1;
            }else{
                end=mid-1;
            }
        }

        // Find last occurrence
        if(result[0] == -1) {
            return result; // Target not found
        }
        start = result[0];
        end = nums.length - 1;
        while(start<=end){
            int mid=start+(end-start)/2;
            if(nums[mid]==target){
                result[1]=mid;
                start=mid+1; // Continue searching in the right half
            }else if(nums[mid]<target){
                start=mid+1;
            }else{
                end=mid-1;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        FindFirstLastOccurance ffl = new FindFirstLastOccurance();
        int[] nums = {5,7,7,8,8,8,10};
        int target = 8;
        int[] result = ffl.searchRange(nums, target);
        System.out.println("The first and last occurrence of " + target + " is: [" + result[0] + ", " + result[1] + "]");
    }
}
