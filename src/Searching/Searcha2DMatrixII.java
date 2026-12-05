package Searching;

public class Searcha2DMatrixII {
    public boolean searchMatrix(int[][] matrix, int target) {
        int start=0;
        int rows = matrix.length;
        int cols = matrix[0].length;
        int end=rows*cols-1;
       while(start <= end){
           int mid=start+(end-start)/2; // Calculate mid index in the 1D representation of the 2D matrix
           int currow=mid/cols;
           int curcol=mid-currow*cols;
           if(matrix[currow][curcol]==target){
               return true;
           }else if(matrix[currow][curcol]<target){// If the target is greater, ignore the left half
               start=mid+1;
           }else{
               end=mid-1;
           }
       }
return false;
    }
    public static void main(String[] args) {
        Searcha2DMatrixII sm = new Searcha2DMatrixII();
        int[][] matrix = {
                {1, 4, 7, 11, 15},
                {2, 5, 8, 12, 19},
                {3, 6, 9, 16, 22},
                {10, 13, 14, 17, 24},
                {18, 21, 23, 26, 30}
        };
        int target = 41;
        boolean result = sm.searchMatrix(matrix, target);
        System.out.println("Is " + target + " present in the matrix? " + result);
    }
}
