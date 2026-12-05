package Searching;

public class SearchA2DMatrix {
    public boolean searchMatrix(int[][] matrix, int target) {
        int start=0;
        int rows = matrix.length;
        int cols = matrix[0].length;
        int end=rows*cols-1;
        while(start <= end) {
            int mid=start+(end-start)/2;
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
        SearchA2DMatrix sm = new SearchA2DMatrix();
        int[][] matrix = {
                {1, 3, 5, 7},
                {10, 11, 16, 20},
                {23, 30, 34, 60}
        };
        int target = 3;
        boolean result = sm.searchMatrix(matrix, target);
        System.out.println("Is " + target + " present in the matrix? " + result);
    }
}
