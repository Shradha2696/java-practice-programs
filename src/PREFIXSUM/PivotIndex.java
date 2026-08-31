package PREFIXSUM;

public class PivotIndex {
    public int pivotIndex(int[] nums) {
        int totalSum = 0;
        for(int i :nums){
            totalSum+=i;
        }
        int leftSum=0;
    for(int i=0;i<nums.length;i++){
        int  rightSum=totalSum-leftSum;
        leftSum+=nums[i];
       if(leftSum==rightSum){
           return i;
       }
    }
    return -1;
    }
    public static void main(String[] args) {
        PivotIndex sol = new PivotIndex();
        int[] arr = {1, 7, 3, 6, 5, 6};
        int pivotIndex = sol.pivotIndex(arr);
        System.out.println("The pivot index is: " + pivotIndex);
    }
}
