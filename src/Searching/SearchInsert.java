package Searching;

public class SearchInsert {
    public int searchInsert(int[] nums, int target) {
                int start = 0;
                int end = nums.length - 1;
                while(start<=end){
                    int mid=start+(end-start)/2;
            if(nums[mid]==target){
                return mid;
            }else if(nums[mid]<target){// If the target is greater, ignore the left half
                start=mid+1;
            }else{
                end=mid-1;
            }
        }
        return start;
    }
        public static void main (String[]args){
            SearchInsert si = new SearchInsert();
            int[] nums = {1, 3, 5, 6};
            int target = 7;
            int result = si.searchInsert(nums, target);
            System.out.println("The target " + target + " should be inserted at index: " + result);
        }
    }
